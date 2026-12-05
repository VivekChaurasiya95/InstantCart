package androidx.camera.core.imagecapture;

import android.util.Size;
import androidx.camera.camera2.internal.z1;
import androidx.camera.core.o1;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public o1 b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f1340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.camera.core.processing.e f1344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.camera.core.processing.e f1345i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.camera.core.impl.j f1338a = new z1(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f1339c = null;

    public a(Size size, int i2, int i3, boolean z, androidx.camera.core.processing.e eVar, androidx.camera.core.processing.e eVar2) {
        if (size == null) {
            com.google.gson.internal.c.s("Null size");
            throw null;
        }
        this.f1340d = size;
        this.f1341e = i2;
        this.f1342f = i3;
        this.f1343g = z;
        this.f1344h = eVar;
        this.f1345i = eVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f1340d.equals(aVar.f1340d) && this.f1341e == aVar.f1341e && this.f1342f == aVar.f1342f && this.f1343g == aVar.f1343g && this.f1344h == aVar.f1344h && this.f1345i == aVar.f1345i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1345i.hashCode() ^ ((((((((((((this.f1340d.hashCode() ^ 1000003) * 1000003) ^ this.f1341e) * 1000003) ^ this.f1342f) * 1000003) ^ (this.f1343g ? 1231 : 1237)) * 583896283) ^ 35) * 1000003) ^ this.f1344h.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{size=" + this.f1340d + ", inputFormat=" + this.f1341e + ", outputFormat=" + this.f1342f + ", virtualCamera=" + this.f1343g + ", imageReaderProxyProvider=null, postviewSize=null, postviewImageFormat=35, requestEdge=" + this.f1344h + ", errorEdge=" + this.f1345i + "}";
    }
}
