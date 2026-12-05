package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9896a = 0;
    public ClipData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f9899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f9900f;

    public e(e eVar) {
        ClipData clipData = eVar.b;
        clipData.getClass();
        this.b = clipData;
        int i2 = eVar.f9897c;
        in.swiggy.android.feature.logout.a.k(i2, 0, 5, "source");
        this.f9897c = i2;
        int i3 = eVar.f9898d;
        if ((i3 & 1) != i3) {
            androidx.compose.runtime.f.j("Requested flags 0x", Integer.toHexString(i3), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.f9898d = i3;
        this.f9899e = eVar.f9899e;
        this.f9900f = eVar.f9900f;
    }

    @Override // androidx.core.view.d
    public void a(Uri uri) {
        this.f9899e = uri;
    }

    @Override // androidx.core.view.f
    public ContentInfo b() {
        return null;
    }

    @Override // androidx.core.view.d
    public g build() {
        return new g(new e(this));
    }

    @Override // androidx.core.view.f
    public ClipData c() {
        return this.b;
    }

    @Override // androidx.core.view.d
    public void d(int i2) {
        this.f9898d = i2;
    }

    @Override // androidx.core.view.f
    public int e() {
        return this.f9898d;
    }

    @Override // androidx.core.view.f
    public int getSource() {
        return this.f9897c;
    }

    @Override // androidx.core.view.d
    public void setExtras(Bundle bundle) {
        this.f9900f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.f9896a) {
            case 1:
                Uri uri = this.f9899e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.b.getDescription());
                sb.append(", source=");
                int i2 = this.f9897c;
                if (i2 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i2 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i2 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i2 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i2 != 4) {
                    strValueOf = i2 != 5 ? String.valueOf(i2) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i3 = this.f9898d;
                sb.append((i3 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i3));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return androidx.camera.camera2.internal.l.v(sb, this.f9900f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ e() {
    }
}
