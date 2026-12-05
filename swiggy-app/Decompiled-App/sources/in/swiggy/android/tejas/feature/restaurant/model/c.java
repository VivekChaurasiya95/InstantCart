package in.swiggy.android.tejas.feature.restaurant.model;

import com.swiggy.gandalf.widgets.v2.NavBarConfig;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String aspectRatio;

    @NotNull
    private final String creativeId;
    private final CTA ctaAction;

    @NotNull
    private final String description;

    @NotNull
    private final String id;

    @NotNull
    private final NavBarConfig navBarConfig;

    @NotNull
    private final String title;

    @NotNull
    private final CollectionMastHeadType type;

    public c(String str, String str2, String str3, String str4, String str5, CollectionMastHeadType collectionMastHeadType, CTA cta, NavBarConfig navBarConfig) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        collectionMastHeadType.getClass();
        this.id = str;
        this.creativeId = str2;
        this.title = str3;
        this.description = str4;
        this.aspectRatio = str5;
        this.type = collectionMastHeadType;
        this.ctaAction = cta;
        this.navBarConfig = navBarConfig;
    }

    public final String a() {
        return this.aspectRatio;
    }

    public final String b() {
        return this.creativeId;
    }

    public final String c() {
        return this.description;
    }

    public final String d() {
        return this.id;
    }

    public final NavBarConfig e() {
        return this.navBarConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.creativeId, cVar.creativeId) && Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.description, cVar.description) && Intrinsics.e(this.aspectRatio, cVar.aspectRatio) && this.type == cVar.type && Intrinsics.e(this.ctaAction, cVar.ctaAction) && Intrinsics.e(this.navBarConfig, cVar.navBarConfig);
    }

    public final String f() {
        return this.title;
    }

    public final CollectionMastHeadType g() {
        return this.type;
    }

    public final int hashCode() {
        int iHashCode = (this.type.hashCode() + w.b(w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.creativeId), 31, this.title), 31, this.description), 31, this.aspectRatio)) * 31;
        CTA cta = this.ctaAction;
        return this.navBarConfig.hashCode() + ((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.creativeId;
        String str3 = this.title;
        String str4 = this.description;
        String str5 = this.aspectRatio;
        CollectionMastHeadType collectionMastHeadType = this.type;
        CTA cta = this.ctaAction;
        NavBarConfig navBarConfig = this.navBarConfig;
        StringBuilder sbW = w.w("CollectionMastheadData(id=", str, ", creativeId=", str2, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", description=", str4, ", aspectRatio=");
        sbW.append(str5);
        sbW.append(", type=");
        sbW.append(collectionMastHeadType);
        sbW.append(", ctaAction=");
        sbW.append(cta);
        sbW.append(", navBarConfig=");
        sbW.append(navBarConfig);
        sbW.append(")");
        return sbW.toString();
    }
}
