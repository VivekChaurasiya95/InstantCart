package in.swiggy.android.composer.feature.remindNudge.data;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HalfCardSectionInfo f38828a;
    public final SubHeaderInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f38832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f38833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f38834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f38835i;

    public a(HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, String str, String str2, String str3, Long l2, Function0 function0, Function0 function1, Function0 function2) {
        this.f38828a = halfCardSectionInfo;
        this.b = subHeaderInfo;
        this.f38829c = str;
        this.f38830d = str2;
        this.f38831e = str3;
        this.f38832f = l2;
        this.f38833g = function0;
        this.f38834h = function1;
        this.f38835i = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f38828a, aVar.f38828a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f38829c, aVar.f38829c) && Intrinsics.e(this.f38830d, aVar.f38830d) && Intrinsics.e(this.f38831e, aVar.f38831e) && Intrinsics.e(this.f38832f, aVar.f38832f) && this.f38833g.equals(aVar.f38833g) && this.f38834h.equals(aVar.f38834h) && this.f38835i.equals(aVar.f38835i);
    }

    public final int hashCode() {
        HalfCardSectionInfo halfCardSectionInfo = this.f38828a;
        int iHashCode = (halfCardSectionInfo == null ? 0 : halfCardSectionInfo.hashCode()) * 31;
        SubHeaderInfo subHeaderInfo = this.b;
        int iHashCode2 = (iHashCode + (subHeaderInfo == null ? 0 : subHeaderInfo.hashCode())) * 31;
        String str = this.f38829c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38830d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38831e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.f38832f;
        return this.f38835i.hashCode() + androidx.activity.a.e(this.f38834h, androidx.activity.a.e(this.f38833g, (iHashCode5 + (l2 != null ? l2.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CBCCRemindNudgeData(headerInfo=");
        sb.append(this.f38828a);
        sb.append(", subHeaderInfo=");
        sb.append(this.b);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, this.f38829c, ", ctaText=", this.f38830d, ", deepLink=");
        sb.append(this.f38831e);
        sb.append(", loaderTimer=");
        sb.append(this.f38832f);
        sb.append(", sendTrackPopupBackdropClickEvent=");
        x0.C(sb, this.f38833g, ", sendTrackPopupCrossClickEvent=", this.f38834h, ", sendTrackPopupClickEvent=");
        return x0.o(sb, this.f38835i, ")");
    }
}
