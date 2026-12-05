package in.swiggy.kmm.asseturlbuilder.util;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f84693a;
    public volatile String b;

    public b(String str, String str2) {
        if (str != "NOT CACHED") {
            this.f84693a = str;
            this.b = "NOT CACHED";
        } else {
            if (str2 == "NOT CACHED") {
                com.google.gson.internal.c.t("Neither encoded nor decoded");
                throw null;
            }
            this.f84693a = "NOT CACHED";
            this.b = str2;
        }
    }
}
