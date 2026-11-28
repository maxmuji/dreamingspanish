package com.bodiug.dreamingspanish;

public final class StartPageTest {
    public static void main(String[] args) {
        String filtered = "https://app.dreaming.com/spanish/browse?level=beginner%2Cintermediate&hide-watched=true";
        require(filtered.equals(StartPage.fromCurrentPage(filtered)), "A filtered browse page can be saved as is");
        require(filtered.equals(StartPage.fromCurrentPage(filtered + "#top")), "The fragment is dropped");
        require("https://app.dreaming.com/french/browse".equals(StartPage.fromCurrentPage("https://app.dreaming.com/french/browse")),
                "Other languages' browse pages qualify");
        require(StartPage.fromCurrentPage("https://app.dreaming.com/spanish/watch?id=abc") == null, "A watch page is not a start page");
        require(StartPage.fromCurrentPage("https://evil.example/spanish/browse") == null, "Other hosts are rejected");
        require(StartPage.fromCurrentPage("http://app.dreaming.com/spanish/browse") == null, "Plain http is rejected");
        require(StartPage.fromCurrentPage("not a url") == null, "Garbage is rejected");
        require(StartPage.fromCurrentPage(null) == null, "Nothing to save without a page");

        require(StartPage.DEFAULT_URL.equals(StartPage.resolve(null)), "No saved page means the default");
        require(StartPage.DEFAULT_URL.equals(StartPage.resolve("https://evil.example/")), "An invalid saved page falls back");
        require(filtered.equals(StartPage.resolve(filtered)), "A valid saved page is used");

        require(StartPage.isSamePage(filtered + "#x", filtered), "Fragments don't matter when comparing");
        require(!StartPage.isSamePage(StartPage.DEFAULT_URL, filtered), "Different filters are different pages");
        require(!StartPage.isSamePage(null, filtered), "No page is never the start page");
        System.out.println("Start page checks passed");
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
