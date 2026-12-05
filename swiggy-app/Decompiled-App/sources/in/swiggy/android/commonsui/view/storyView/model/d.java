package in.swiggy.android.commonsui.view.storyView.model;

import androidx.camera.camera2.internal.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f32959f = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(4)), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BrandPageMediaType f32960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f32961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f32962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32963e;

    public /* synthetic */ d(int i2, BrandPageMediaType brandPageMediaType, String str, String str2, String str3, String str4) {
        this.f32960a = (i2 & 1) == 0 ? BrandPageMediaType.NONE : brandPageMediaType;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f32961c = null;
        } else {
            this.f32961c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f32962d = null;
        } else {
            this.f32962d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f32963e = null;
        } else {
            this.f32963e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f32960a == dVar.f32960a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f32961c, dVar.f32961c) && Intrinsics.e(this.f32962d, dVar.f32962d) && Intrinsics.e(this.f32963e, dVar.f32963e);
    }

    public final int hashCode() {
        BrandPageMediaType brandPageMediaType = this.f32960a;
        int iHashCode = (brandPageMediaType == null ? 0 : brandPageMediaType.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f32961c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f32962d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f32963e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f32961c;
        String str2 = this.f32962d;
        StringBuilder sb = new StringBuilder("BrandPagesData(mediaType=");
        sb.append(this.f32960a);
        sb.append(", mediaId=");
        sb.append(this.b);
        sb.append(", durationSeen=");
        androidx.compose.ui.unit.a.z(sb, str, ", totalDuration=", str2, ", thumbnail=");
        return l.v(sb, this.f32963e, ")");
    }

    public d(BrandPageMediaType brandPageMediaType, String str, String str2, String str3, String str4) {
        this.f32960a = brandPageMediaType;
        this.b = str;
        this.f32961c = str2;
        this.f32962d = str3;
        this.f32963e = str4;
    }

    public /* synthetic */ d(BrandPageMediaType brandPageMediaType, String str) {
        this(brandPageMediaType, str, "", "", null);
    }
}
