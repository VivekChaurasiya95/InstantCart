package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9888a = 0;
    public final Object b;

    public c(ClipData clipData, int i2) {
        this.b = androidx.camera.camera2.internal.m1.a(clipData, i2);
    }

    @Override // androidx.core.view.d
    public void a(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    @Override // androidx.core.view.f
    public ContentInfo b() {
        return (ContentInfo) this.b;
    }

    @Override // androidx.core.view.d
    public g build() {
        return new g(new c(((ContentInfo.Builder) this.b).build()));
    }

    @Override // androidx.core.view.f
    public ClipData c() {
        return ((ContentInfo) this.b).getClip();
    }

    @Override // androidx.core.view.d
    public void d(int i2) {
        ((ContentInfo.Builder) this.b).setFlags(i2);
    }

    @Override // androidx.core.view.f
    public int e() {
        return ((ContentInfo) this.b).getFlags();
    }

    @Override // androidx.core.view.f
    public int getSource() {
        return ((ContentInfo) this.b).getSource();
    }

    @Override // androidx.core.view.d
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    public String toString() {
        switch (this.f9888a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.b) + "}";
            default:
                return super.toString();
        }
    }

    public c(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.b = contentInfo;
    }
}
