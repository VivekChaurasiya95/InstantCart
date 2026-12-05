package in.swiggy.android.tejas.feature.dynamicwidget.transformer;

import com.swiggy.android.dw.schema.model.v2.properties.h;
import com.swiggy.android.dw.schema.properties.b0;
import com.swiggy.android.dw.schema.properties.b1;
import com.swiggy.android.dw.schema.properties.u0;
import com.swiggy.android.dw.schema.properties.u7;
import com.swiggy.android.dw.schema.properties.v0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final Map<String, u7> analytics;
    private final b0 background;
    private final h border;
    private final v0 clickTarget;
    private final b1 cornerRadius;
    private final Boolean isVisible;

    public c(b0 b0Var, h hVar, Boolean bool, u0 u0Var, LinkedHashMap linkedHashMap, b1 b1Var) {
        this.background = b0Var;
        this.border = hVar;
        this.isVisible = bool;
        this.clickTarget = u0Var;
        this.analytics = linkedHashMap;
        this.cornerRadius = b1Var;
    }

    public final Map a() {
        return this.analytics;
    }

    public final b0 b() {
        return this.background;
    }

    public final h c() {
        return this.border;
    }

    public final v0 d() {
        return this.clickTarget;
    }

    public final b1 e() {
        return this.cornerRadius;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.background, cVar.background) && Intrinsics.e(this.border, cVar.border) && Intrinsics.e(this.isVisible, cVar.isVisible) && Intrinsics.e(this.clickTarget, cVar.clickTarget) && Intrinsics.e(this.analytics, cVar.analytics) && Intrinsics.e(this.cornerRadius, cVar.cornerRadius);
    }

    public final Boolean f() {
        return this.isVisible;
    }

    public final int hashCode() {
        b0 b0Var = this.background;
        int iHashCode = (b0Var == null ? 0 : b0Var.hashCode()) * 31;
        h hVar = this.border;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        Boolean bool = this.isVisible;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        v0 v0Var = this.clickTarget;
        int iHashCode4 = (iHashCode3 + (v0Var == null ? 0 : v0Var.hashCode())) * 31;
        Map<String, u7> map = this.analytics;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        b1 b1Var = this.cornerRadius;
        return iHashCode5 + (b1Var != null ? b1Var.hashCode() : 0);
    }

    public final String toString() {
        return "ViewPresentation(background=" + this.background + ", border=" + this.border + ", isVisible=" + this.isVisible + ", clickTarget=" + this.clickTarget + ", analytics=" + this.analytics + ", cornerRadius=" + this.cornerRadius + ")";
    }
}
