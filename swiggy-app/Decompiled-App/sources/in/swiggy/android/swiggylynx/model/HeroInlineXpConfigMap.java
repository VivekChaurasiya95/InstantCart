package in.swiggy.android.swiggylynx.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/HeroInlineXpConfigMap;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class HeroInlineXpConfigMap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64858a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f64860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f64861e;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/HeroInlineXpConfigMap$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/HeroInlineXpConfigMap;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return HeroInlineXpConfigMap$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ HeroInlineXpConfigMap(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, HeroInlineXpConfigMap$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64858a = str;
        this.b = str2;
        this.f64859c = str3;
        this.f64860d = str4;
        this.f64861e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeroInlineXpConfigMap)) {
            return false;
        }
        HeroInlineXpConfigMap heroInlineXpConfigMap = (HeroInlineXpConfigMap) obj;
        return Intrinsics.e(this.f64858a, heroInlineXpConfigMap.f64858a) && Intrinsics.e(this.b, heroInlineXpConfigMap.b) && Intrinsics.e(this.f64859c, heroInlineXpConfigMap.f64859c) && Intrinsics.e(this.f64860d, heroInlineXpConfigMap.f64860d) && Intrinsics.e(this.f64861e, heroInlineXpConfigMap.f64861e);
    }

    public final int hashCode() {
        String str = this.f64858a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f64859c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f64860d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f64861e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HeroInlineXpConfigMap(food=", this.f64858a, ", dineout=", this.b, ", instamart=");
        androidx.compose.ui.unit.a.z(sbW, this.f64859c, ", scenes=", this.f64860d, ", stealDeal=");
        return l.v(sbW, this.f64861e, ")");
    }

    public HeroInlineXpConfigMap(String str, String str2, String str3, String str4, String str5) {
        this.f64858a = str;
        this.b = str2;
        this.f64859c = str3;
        this.f64860d = str4;
        this.f64861e = str5;
    }
}
