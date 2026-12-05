package in.swiggy.android.tejas.feature.listing.timernudge.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final CTAInfo action;
    private final String backgroundColor;

    @NotNull
    private final MediaCreative creative;

    @NotNull
    private final CrossButton crossButton;
    private final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b engagement;
    private final long expiresIn;

    @NotNull
    private final FrequencyCappingInfo frequencyCappingInfo;

    @NotNull
    private final String id;
    private final c offerTimerTextInfo;

    @NotNull
    private final TextInfo textInfo;

    public a(String str, TextInfo textInfo, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar, CrossButton crossButton, String str2, CTAInfo cTAInfo, MediaCreative mediaCreative, long j2, FrequencyCappingInfo frequencyCappingInfo, c cVar) {
        this.id = str;
        this.textInfo = textInfo;
        this.engagement = bVar;
        this.crossButton = crossButton;
        this.backgroundColor = str2;
        this.action = cTAInfo;
        this.creative = mediaCreative;
        this.expiresIn = j2;
        this.frequencyCappingInfo = frequencyCappingInfo;
        this.offerTimerTextInfo = cVar;
    }

    public final CTAInfo a() {
        return this.action;
    }

    public final String b() {
        return this.backgroundColor;
    }

    public final MediaCreative c() {
        return this.creative;
    }

    public final CrossButton d() {
        return this.crossButton;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b e() {
        return this.engagement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.textInfo, aVar.textInfo) && Intrinsics.e(this.engagement, aVar.engagement) && Intrinsics.e(this.crossButton, aVar.crossButton) && Intrinsics.e(this.backgroundColor, aVar.backgroundColor) && Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.creative, aVar.creative) && this.expiresIn == aVar.expiresIn && Intrinsics.e(this.frequencyCappingInfo, aVar.frequencyCappingInfo) && Intrinsics.e(this.offerTimerTextInfo, aVar.offerTimerTextInfo);
    }

    public final long f() {
        return this.expiresIn;
    }

    public final FrequencyCappingInfo g() {
        return this.frequencyCappingInfo;
    }

    public final String h() {
        return this.id;
    }

    public final int hashCode() {
        int iHashCode = (this.textInfo.hashCode() + (this.id.hashCode() * 31)) * 31;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = this.engagement;
        int iHashCode2 = (this.crossButton.hashCode() + ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31;
        String str = this.backgroundColor;
        int iHashCode3 = (this.frequencyCappingInfo.hashCode() + l.c((this.creative.hashCode() + ((this.action.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31, this.expiresIn)) * 31;
        c cVar = this.offerTimerTextInfo;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final c i() {
        return this.offerTimerTextInfo;
    }

    public final TextInfo j() {
        return this.textInfo;
    }

    public final String toString() {
        return "ReminderBanner(id=" + this.id + ", textInfo=" + this.textInfo + ", engagement=" + this.engagement + ", crossButton=" + this.crossButton + ", backgroundColor=" + this.backgroundColor + ", action=" + this.action + ", creative=" + this.creative + ", expiresIn=" + this.expiresIn + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ", offerTimerTextInfo=" + this.offerTimerTextInfo + ")";
    }
}
