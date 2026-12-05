package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final Object cta;
    private final SeparatorConfig separatorConfig;

    @NotNull
    private final CtaType type;

    public a(SeparatorConfig separatorConfig, CtaType ctaType, CTA cta) {
        ctaType.getClass();
        this.separatorConfig = separatorConfig;
        this.type = ctaType;
        this.cta = cta;
    }

    public final Object a() {
        return this.cta;
    }

    public final SeparatorConfig b() {
        return this.separatorConfig;
    }

    public final CtaType c() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.separatorConfig, aVar.separatorConfig) && this.type == aVar.type && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        SeparatorConfig separatorConfig = this.separatorConfig;
        int iHashCode = (this.type.hashCode() + ((separatorConfig == null ? 0 : separatorConfig.hashCode()) * 31)) * 31;
        Object obj = this.cta;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        SeparatorConfig separatorConfig = this.separatorConfig;
        CtaType ctaType = this.type;
        Object obj = this.cta;
        StringBuilder sb = new StringBuilder("CtaDetail(separatorConfig=");
        sb.append(separatorConfig);
        sb.append(", type=");
        sb.append(ctaType);
        sb.append(", cta=");
        return androidx.activity.a.o(sb, obj, ")");
    }
}
