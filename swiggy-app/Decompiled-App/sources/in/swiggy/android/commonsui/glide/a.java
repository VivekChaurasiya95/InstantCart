package in.swiggy.android.commonsui.glide;

import com.bumptech.glide.load.model.m;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f32265i;

    public a(String str, String str2) {
        super(str);
        this.f32265i = str2;
    }

    @Override // com.bumptech.glide.load.model.m
    public final String c() {
        String str = this.f32265i;
        if (str != null) {
            return str;
        }
        String strD = d();
        strD.getClass();
        return strD;
    }
}
