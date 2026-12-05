package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements in.swiggy.android.mvvm.base.a {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.digitalmenuActionWidget.datamodel.a f46406a;

    public h(String str, in.swiggy.android.dash.tracking.cards.viewmodels.l lVar) {
        this.f46406a = new in.swiggy.dls.do_component_kit.digitalmenuActionWidget.datamodel.a(new DoTextInfoV2(str != null ? "Switch to ".concat(str) : "", TextColor.COLOR_PRIMARY, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, str != null), lVar);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
