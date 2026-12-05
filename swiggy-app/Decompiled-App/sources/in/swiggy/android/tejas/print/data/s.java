package in.swiggy.android.tejas.print.data;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class s {

    @NotNull
    private final String docId;
    private final Map<String, String> headers;

    @NotNull
    private final String id;

    @NotNull
    private final String url;

    @NotNull
    public static final r Companion = new r(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(7))};

    public /* synthetic */ s(int i2, String str, String str2, String str3, Map map) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, q.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.url = str2;
        this.docId = str3;
        if ((i2 & 8) == 0) {
            this.headers = null;
        } else {
            this.headers = map;
        }
    }

    public static final /* synthetic */ void f(s sVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        bVar.z(serialDescriptor, 0, sVar.id);
        bVar.z(serialDescriptor, 1, sVar.url);
        bVar.z(serialDescriptor, 2, sVar.docId);
        if (!bVar.o(serialDescriptor) && sVar.headers == null) {
            return;
        }
        bVar.i(serialDescriptor, 3, lazyArr[3].getF87262a(), sVar.headers);
    }

    public final String b() {
        return this.docId;
    }

    public final Map c() {
        return this.headers;
    }

    public final String d() {
        return this.id;
    }

    public final String e() {
        return this.url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.id, sVar.id) && Intrinsics.e(this.url, sVar.url) && Intrinsics.e(this.docId, sVar.docId) && Intrinsics.e(this.headers, sVar.headers);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.id.hashCode() * 31, 31, this.url), 31, this.docId);
        Map<String, String> map = this.headers;
        return iB + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.url;
        String str3 = this.docId;
        Map<String, String> map = this.headers;
        StringBuilder sbW = defpackage.w.w("PreSignedUrlResponseModel(id=", str, ", url=", str2, ", docId=");
        sbW.append(str3);
        sbW.append(", headers=");
        sbW.append(map);
        sbW.append(")");
        return sbW.toString();
    }
}
