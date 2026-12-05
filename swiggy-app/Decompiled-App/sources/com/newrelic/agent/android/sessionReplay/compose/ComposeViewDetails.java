package com.newrelic.agent.android.sessionReplay.compose;

import android.graphics.Rect;
import androidx.activity.a;
import androidx.compose.ui.geometry.c;
import androidx.compose.ui.layout.d1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import com.newrelic.agent.android.aei.b;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ComposeViewDetails {
    public String backgroundColor;
    public final float density;
    public final Rect frame;
    public final boolean isHidden;
    public float paddingBottom;
    public float paddingLeft;
    public float paddingRight;
    public float paddingTop;
    public final int parentId;
    public final t semanticsNode;
    public final int viewId;
    public final String viewName;

    public ComposeViewDetails(t tVar, float f2) {
        this.semanticsNode = tVar;
        this.density = f2;
        t1 placeable = ReflectionUtils.getPlaceable(ReflectionUtils.getLayoutNode(tVar));
        this.backgroundColor = extractBackgroundColor(tVar);
        c cVarG = tVar.g();
        tVar.f8247c.t().forEach(new b(this, 2));
        int i2 = (int) (cVarG.f6993a / f2);
        int i3 = (int) (cVarG.b / f2);
        int i4 = (int) (cVarG.f6994c / f2);
        int i5 = (int) (cVarG.f6995d / f2);
        if (cVarG != new c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && placeable != null) {
            i4 = i2 + ((int) (placeable.f7711a / f2));
            i5 = i3 + ((int) (placeable.b / f2));
        }
        this.frame = new Rect(i2, i3, i4, i5);
        this.isHidden = extractVisibility(tVar);
        this.viewName = extractViewName(tVar);
        this.viewId = tVar.f8250f;
        this.parentId = generateParentId(tVar);
    }

    private String extractBackgroundColor(t tVar) {
        return "transparent";
    }

    private String extractViewName(t tVar) {
        n nVarK = tVar.k();
        a0 a0Var = w.z;
        if (nVarK.f8241a.c(a0Var)) {
            return "Compose" + ((k) tVar.k().c(a0Var));
        }
        if (tVar.k().f8241a.c(w.C)) {
            return "ComposeText";
        }
        if (tVar.k().f8241a.c(m.b)) {
            return "ComposeButton";
        }
        return tVar.k().f8241a.c(w.f8255a) ? "ComposeView" : "ComposeNode";
    }

    private boolean extractVisibility(t tVar) {
        try {
            c cVarN = tVar.n();
            return cVarN.f6994c - cVarN.f6993a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || cVarN.f6995d - cVarN.b <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } catch (NoSuchMethodError unused) {
            c cVarG = tVar.g();
            return cVarG.f6994c - cVarG.f6993a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || cVarG.f6995d - cVarG.b <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
    }

    private String generateBackgroundColorCss() {
        StringBuilder sb = new StringBuilder();
        String str = this.backgroundColor;
        if (str != null && !str.isEmpty() && !this.backgroundColor.equals("transparent")) {
            sb.append("background-color: #");
            sb.append(this.backgroundColor);
            sb.append(";");
        }
        return sb.toString();
    }

    private String generateComposeCss() {
        StringBuilder sb = new StringBuilder();
        n nVarK = this.semanticsNode.k();
        if (nVarK.f8241a.c(w.C)) {
            sb.append("display: flex;align-items: center;justify-content: center;");
        }
        return sb.toString();
    }

    private int generateParentId(t tVar) {
        t tVarL = tVar.l();
        if (tVarL != null) {
            return generateStableId(tVarL);
        }
        return 0;
    }

    private String generatePositionCss() {
        StringBuilder sb = new StringBuilder("position: fixed;left: ");
        sb.append(this.frame.left);
        sb.append("px;top: ");
        sb.append(this.frame.top);
        sb.append("px;width: ");
        sb.append(this.frame.width());
        sb.append("px;height: ");
        sb.append(this.frame.height());
        sb.append("px;padding-top:");
        return a.h(this.paddingTop, "px;", sb);
    }

    private int generateStableId(t tVar) {
        return tVar.f8250f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0(d1 d1Var) {
        boolean zContains = d1Var.f7623a.toString().contains("androidx.compose.foundation.layout.PaddingElement");
        q qVar = d1Var.f7623a;
        if (!zContains) {
            if (qVar.toString().contains(ComposeSessionReplayConstants.ReflectionFields.BACKGROUND_ELEMENT_CLASS)) {
                try {
                    this.backgroundColor = SemanticsNodeUtil.INSTANCE.getBackgroundColor(qVar);
                    return;
                } catch (ClassNotFoundException unused) {
                    return;
                }
            }
            return;
        }
        try {
            this.paddingTop = ReflectionUtils.getPaddingTop(qVar);
            this.paddingBottom = ReflectionUtils.getPaddingBottom(qVar);
            this.paddingLeft = ReflectionUtils.getPaddingStart(qVar);
            this.paddingRight = ReflectionUtils.getPaddingEnd(qVar);
        } catch (ClassNotFoundException unused2) {
            this.paddingTop = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.paddingBottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.paddingLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.paddingRight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ComposeViewDetails composeViewDetails = (ComposeViewDetails) obj;
            if (this.viewId == composeViewDetails.viewId && this.isHidden == composeViewDetails.isHidden && Objects.equals(this.frame, composeViewDetails.frame) && Objects.equals(this.backgroundColor, composeViewDetails.backgroundColor) && Objects.equals(this.viewName, composeViewDetails.viewName)) {
                return true;
            }
        }
        return false;
    }

    public String generateCssDescription() {
        return " #" + getCssSelector() + " { " + generateInlineCSS();
    }

    public String generateInlineCSS() {
        StringBuilder sb = new StringBuilder();
        sb.append(generatePositionCss());
        sb.append(" ");
        sb.append(generateBackgroundColorCss());
        sb.append(" ");
        sb.append(generateComposeCss());
        if (this.isHidden) {
            sb.append("visibility: hidden;");
        }
        return sb.toString();
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getCssSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public Rect getFrame() {
        return this.frame;
    }

    public String getText() {
        return hasText() ? ((List) this.semanticsNode.k().c(w.C)).toString() : "";
    }

    public int getViewId() {
        return this.viewId;
    }

    public String getViewName() {
        return this.viewName;
    }

    public boolean hasText() {
        t tVar = this.semanticsNode;
        if (tVar != null) {
            return tVar.k().f8241a.c(w.C);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.viewId), this.frame, this.backgroundColor, Boolean.valueOf(this.isHidden), this.viewName);
    }

    public boolean isHidden() {
        return this.isHidden;
    }
}
