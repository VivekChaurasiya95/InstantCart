package in.swiggy.kmm.asseturlbuilder.util;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends e {
    public d(String str) {
        super(str, str);
        if (str != null && str.length() != 0) {
            com.google.gson.internal.c.t("Expected empty value, got: ".concat(str));
            throw null;
        }
        this.b = str;
        this.f84693a = this.b;
    }
}
