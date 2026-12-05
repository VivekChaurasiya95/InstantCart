package in.swiggy.android.compose.instamart.giftcard.customization.data;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements kotlinx.serialization.json.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f33199a;

    public d(String[] strArr) {
        this.f33199a = strArr;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        return kotlinx.serialization.json.v.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return (obj instanceof kotlinx.serialization.json.v) && Arrays.equals(this.f33199a, ((kotlinx.serialization.json.v) obj).names());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return Arrays.hashCode(this.f33199a) ^ 397397176;
    }

    @Override // kotlinx.serialization.json.v
    public final /* synthetic */ String[] names() {
        return this.f33199a;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return defpackage.w.D("@kotlinx.serialization.json.JsonNames(names=", Arrays.toString(this.f33199a), ")");
    }
}
