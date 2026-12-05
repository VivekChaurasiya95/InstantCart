package in.swiggy.dls.do_component_kit.dineout.edp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.k;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.databinding.a0;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/edp/ui/EdpBookNowWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/dineout/datamodel/a;)V", "setEdpBookNowDataModel", "value", "a", "Lin/swiggy/dls/do_component_kit/dineout/datamodel/a;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdpBookNowWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82745c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.dineout.datamodel.a model;
    public final a0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdpBookNowWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (a0) h.d(LayoutInflater.from(context), g.dls_ck_edp_book_now_widget, this, true, null);
    }

    private final void setModel(in.swiggy.dls.do_component_kit.dineout.datamodel.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            l(aVar);
        }
    }

    public final void l(in.swiggy.dls.do_component_kit.dineout.datamodel.a aVar) {
        int i2;
        int i3;
        setOnClickListener(new com.google.android.exoplayer2.ui.a0(8));
        k kVar = aVar.f82694h;
        DoTextInfoV2 doTextInfoV2 = aVar.b;
        in.swiggy.dls.do_component_kit.dineout.datamodel.b bVar = aVar.f82688a;
        boolean z = kVar != null;
        a0 a0Var = this.b;
        CardContainer cardContainer = a0Var.x;
        DlsTextView dlsTextView = a0Var.D;
        DlsTextView dlsTextView2 = a0Var.E;
        NormalButton normalButton = a0Var.y;
        DlsTextView dlsTextView3 = a0Var.z;
        NudgeCallOutView nudgeCallOutView = a0Var.B;
        cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_TERTIARY, 2.0f), f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, aVar.f82693g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        if (z) {
            nudgeCallOutView.setNudgeCallOutModel(kVar);
            i2 = 1;
            nudgeCallOutView.setEmbeddedInParent(true);
            nudgeCallOutView.setVisibility(0);
        } else {
            i2 = 1;
            nudgeCallOutView.setNudgeCallOutModel(null);
            nudgeCallOutView.setVisibility(8);
        }
        int i4 = a.f82750a[aVar.f82692f.ordinal()];
        if (i4 != i2) {
            if (i4 != 2) {
                if (i4 == 3) {
                    return;
                }
                p.j();
                return;
            }
            DlsTextView dlsTextView4 = a0Var.w;
            dlsTextView4.setVisibility(0);
            a0Var.A.setVisibility(8);
            normalButton.setVisibility(8);
            if (bVar != null) {
                dlsTextView4.setText(bVar.f82696a);
                dlsTextView4.setTextColor(bVar.f82697c);
                TextStyleV2 textStyleV2 = bVar.f82699e;
                if (textStyleV2 != null) {
                    dlsTextView4.setTextStyleV2(textStyleV2);
                    return;
                }
                return;
            }
            return;
        }
        if (bVar != null) {
            String str = bVar.b;
            String str2 = bVar.f82696a;
            if (str2 == null || str2.length() == 0) {
                dlsTextView2.setVisibility(8);
            } else {
                dlsTextView2.setText(str2);
                dlsTextView2.setTextColor(bVar.f82697c);
                TextStyleV2 textStyleV3 = bVar.f82699e;
                if (textStyleV3 != null) {
                    dlsTextView2.setTextStyleV2(textStyleV3);
                }
            }
            if (str == null || str.length() == 0) {
                i3 = 8;
                dlsTextView.setVisibility(8);
            } else {
                dlsTextView.setText(str);
                dlsTextView.setTextColor(bVar.f82698d);
                TextStyleV2 textStyleV4 = bVar.f82700f;
                if (textStyleV4 != null) {
                    dlsTextView.setTextStyleV2(textStyleV4);
                }
                i3 = 8;
            }
        } else {
            i3 = 8;
        }
        int length = doTextInfoV2.f79601a.length();
        DlsStrikethroughTextView dlsStrikethroughTextView = a0Var.C;
        if (length > 0) {
            dlsStrikethroughTextView.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsStrikethroughTextView, doTextInfoV2);
        } else {
            dlsStrikethroughTextView.setVisibility(i3);
        }
        DoTextInfoV2 doTextInfoV3 = aVar.f82695i;
        if (!doTextInfoV3.f79603d || StringsKt.T(doTextInfoV3.f79601a)) {
            dlsTextView3.setText((CharSequence) null);
            dlsTextView3.setVisibility(8);
        } else {
            dlsTextView3.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView3, doTextInfoV3);
            dlsTextView3.setVisibility(0);
        }
        normalButton.setEnabled(!aVar.f82691e);
        normalButton.setText(aVar.f82689c);
        normalButton.setOnClickListener(new q(aVar, 15));
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.dineout.datamodel.a model) {
        model.getClass();
        setModel(model);
    }

    public final void setEdpBookNowDataModel(in.swiggy.dls.do_component_kit.dineout.datamodel.a model) {
        setModel(model);
        if (model != null) {
            l(model);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.dineout.datamodel.a m435getDataModel() {
        return this.model;
    }

    public /* synthetic */ EdpBookNowWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
