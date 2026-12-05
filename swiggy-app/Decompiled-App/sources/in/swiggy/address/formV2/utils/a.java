package in.swiggy.address.formV2.utils;

import kotlin.text.Regex;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f28364a = new Regex("^[a-zA-Z0-9\\s.,\\-/():'#&]*$");
    public static final Regex b = new Regex("^[a-zA-Z\\s.'\\-]*$");

    public static boolean a(String str) {
        str.getClass();
        return b.f(str);
    }
}
