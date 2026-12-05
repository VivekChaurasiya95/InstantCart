package in.swiggy.android.commons.utils;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f31978a;
    public final Integer b;

    public h0(Integer num, Integer num2) {
        this.f31978a = num;
        this.b = num2;
        if (num.compareTo(num2) <= 0) {
            return;
        }
        com.google.gson.internal.c.t("lower must be less than or equal to upper");
        throw null;
    }
}
