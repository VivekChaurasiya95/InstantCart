package in.swiggy.android.swiggylynx.utils;

import in.swiggy.android.repositories.cart.services.MroCartScope;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f66057a;

    static {
        int[] iArr = new int[MroCartScope.values().length];
        try {
            iArr[MroCartScope.AIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MroCartScope.MRO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f66057a = iArr;
    }
}
