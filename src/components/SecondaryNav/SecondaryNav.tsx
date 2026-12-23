import Link from '@docusaurus/Link';
import { useLocation } from '@docusaurus/router';
import type { ProductItem } from '@site/src/components/ModMegaMenu/types';
import type { NavLink } from '@site/src/config/megaMenuData';
import clsx from 'clsx';
import { ChevronDown } from 'lucide-react';
import { type FunctionComponent, useCallback, useEffect, useRef, useState } from 'react';
import styles from './SecondaryNav.module.css';

export type SecondaryNavProps = {
  /** Product items to display as links */
  products: ProductItem[];
  /** Items for the "Releases" dropdown */
  releasesItems: NavLink[];
  /** Standalone link shown beside the "Releases" dropdown */
  whatsNewLink: NavLink;
};

/**
 * Secondary navigation bar displayed below the primary navbar on desktop.
 * Shows product links, a "What's New" link, and a "Releases" dropdown.
 * Hidden on mobile where the MegaMenu handles navigation.
 */
export const SecondaryNav: FunctionComponent<SecondaryNavProps> = ({
  products,
  releasesItems,
  whatsNewLink,
}) => {
  const [releasesOpen, setReleasesOpen] = useState(false);
  const releasesRef = useRef<HTMLDivElement>(null);
  const location = useLocation();

  const isPathActive = (href: string) => {
    // Case-insensitive: some category slugs differ in case from their doc routes — e.g. the DX
    // section slug is `/administrator-documentation/moderne-DX` but its pages live under
    // `…/moderne-dx/…`, so a case-sensitive match would never highlight DX.
    return location.pathname.toLowerCase().startsWith(href.toLowerCase());
  };

  const isProductActive = (product: ProductItem) =>
    [product.href, ...(product.activePaths ?? [])].some(isPathActive);

  const isDropdownItemActive = (itemHref: string) => {
    // Don't mark external links as active
    if (itemHref.startsWith('http')) {
      return false;
    }
    return location.pathname.startsWith(itemHref);
  };

  // The Releases dropdown is active when the current page lives under one of its items.
  const isReleasesActive = releasesItems.some((item) => isDropdownItemActive(item.href));

  const closeReleases = useCallback(() => {
    setReleasesOpen(false);
  }, []);

  // Close dropdown when clicking outside
  useEffect(() => {
    const handleClickOutside = (event: MouseEvent) => {
      const target = event.target as Node;
      if (releasesRef.current && !releasesRef.current.contains(target)) {
        closeReleases();
      }
    };

    if (releasesOpen) {
      document.addEventListener('mousedown', handleClickOutside);
    }

    return () => {
      document.removeEventListener('mousedown', handleClickOutside);
    };
  }, [releasesOpen, closeReleases]);

  // Close dropdown on Escape key
  useEffect(() => {
    const handleEscape = (event: KeyboardEvent) => {
      if (event.key === 'Escape') {
        closeReleases();
      }
    };

    if (releasesOpen) {
      document.addEventListener('keydown', handleEscape);
    }

    return () => {
      document.removeEventListener('keydown', handleEscape);
    };
  }, [releasesOpen, closeReleases]);

  return (
    <nav className={styles.secondaryNav} aria-label="Product navigation">
      <div className={styles.leftSection}>
        <div className={styles.productLinks}>
          {products.map((product) => (
            <Link
              key={product.name}
              href={product.href}
              className={clsx(styles.productLink, {
                [styles.productLinkActive]: isProductActive(product),
              })}
              aria-current={isProductActive(product) ? 'page' : undefined}
            >
              {product.name}
            </Link>
          ))}
        </div>
      </div>
      <div className={styles.rightSection}>
        <Link
          href={whatsNewLink.href}
          className={clsx(styles.productLink, {
            [styles.productLinkActive]: isPathActive(whatsNewLink.href),
          })}
          aria-current={isPathActive(whatsNewLink.href) ? 'page' : undefined}
        >
          {whatsNewLink.name}
        </Link>
        <div className={styles.dropdownWrapper} ref={releasesRef}>
          <button
            className={clsx(styles.dropdownButton, {
              [styles.dropdownButtonOpen]: releasesOpen,
              [styles.dropdownButtonActive]: isReleasesActive,
            })}
            onClick={() => setReleasesOpen((prev) => !prev)}
            aria-expanded={releasesOpen}
            aria-haspopup="true"
          >
            Releases
            <ChevronDown
              size={16}
              className={clsx(styles.chevron, {
                [styles.chevronOpen]: releasesOpen,
              })}
            />
          </button>
          {releasesOpen && (
            <div className={clsx(styles.dropdown, styles.dropdownRight)} role="menu">
              {releasesItems.map((item) => (
                <Link
                  key={item.name}
                  href={item.href}
                  className={clsx(styles.dropdownLink, {
                    [styles.dropdownLinkActive]: isDropdownItemActive(item.href),
                  })}
                  role="menuitem"
                  onClick={closeReleases}
                  target={item.external ? '_blank' : undefined}
                  rel={item.external ? 'noopener noreferrer' : undefined}
                  aria-current={isDropdownItemActive(item.href) ? 'page' : undefined}
                >
                  {item.name}
                </Link>
              ))}
            </div>
          )}
        </div>
      </div>
    </nav>
  );
};

SecondaryNav.displayName = 'SecondaryNav';
