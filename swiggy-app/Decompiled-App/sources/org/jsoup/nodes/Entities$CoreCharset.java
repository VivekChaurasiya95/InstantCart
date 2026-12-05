package org.jsoup.nodes;

/* JADX INFO: loaded from: classes8.dex */
enum Entities$CoreCharset {
    ascii,
    utf,
    fallback;

    public static Entities$CoreCharset byName(String str) {
        if (str.equals("US-ASCII")) {
            return ascii;
        }
        return str.startsWith("UTF-") ? utf : fallback;
    }
}
