package com.bodiug.dreamingspanish;

import java.net.URI;
import java.net.URISyntaxException;

/** Decides which pages may become the start page and normalizes them for comparison. */
final class StartPage {
    static final String DEFAULT_URL =
            "https://app.dreaming.com/spanish/browse?level=beginner%2Cintermediate&hide-watched=true";

    private StartPage() {
    }

    /**
     * Returns the page to save as the start page, or null if it isn't a Dreaming browse page.
     * Only browse pages qualify so a saved start page always lands on the video list.
     */
    static String fromCurrentPage(String url) {
        URI uri = parse(url);
        if (uri == null
                || !"https".equals(uri.getScheme())
                || !"app.dreaming.com".equals(uri.getHost())
                || uri.getPort() != -1
                || uri.getPath() == null
                || !uri.getPath().matches("/[a-z-]+/browse/?")) {
            return null;
        }
        return withoutFragment(url);
    }

    /** The saved start page if it is still valid, otherwise the default. */
    static String resolve(String saved) {
        String page = saved == null ? null : fromCurrentPage(saved);
        return page == null ? DEFAULT_URL : page;
    }

    static boolean isSamePage(String url, String startUrl) {
        return url != null && startUrl != null && withoutFragment(url).equals(withoutFragment(startUrl));
    }

    private static String withoutFragment(String url) {
        int hash = url.indexOf('#');
        return hash < 0 ? url : url.substring(0, hash);
    }

    private static URI parse(String url) {
        if (url == null) return null;
        try {
            return new URI(url);
        } catch (URISyntaxException e) {
            return null;
        }
    }
}
