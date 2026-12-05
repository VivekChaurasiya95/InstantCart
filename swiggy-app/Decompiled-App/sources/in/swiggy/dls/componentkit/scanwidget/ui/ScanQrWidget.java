package in.swiggy.dls.componentkit.scanwidget.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.databinding.f2;
import in.swiggy.dls.componentkit.deals.datamodels.a;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.componentkit.scanwidget.datamodel.b;
import in.swiggy.dls.componentkit.scanwidget.datamodel.c;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0013¨\u0006\u001c"}, d2 = {"Lin/swiggy/dls/componentkit/scanwidget/ui/ScanQrWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/scanwidget/datamodel/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/componentkit/deals/datamodels/a;", "cta", "", "setButtonData", "(Lin/swiggy/dls/componentkit/deals/datamodels/a;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/scanwidget/datamodel/c;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/scanwidget/datamodel/c;)V", "setDataModel2", "Landroid/widget/FrameLayout;", "getCameraPreviewContainer", "()Landroid/widget/FrameLayout;", "value", "a", "Lin/swiggy/dls/componentkit/scanwidget/datamodel/c;", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScanQrWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f81936c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public c model;
    public final f2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanQrWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (f2) h.d(LayoutInflater.from(context), i.dls_ck_scan_qr_widget, this, true, null);
    }

    private final void setButtonData(a cta) {
        Unit unit;
        if (cta != null) {
            f2 f2Var = this.b;
            f2Var.y.setText(cta.f80840a);
            NormalButton normalButton = f2Var.y;
            c cVar = this.model;
            if (cVar != null) {
                normalButton.setOnClickListener(new d0(5, cVar.f81934c, cta));
                unit = Unit.f87273a;
            } else {
                unit = null;
            }
            normalButton.setTag(unit);
            c cVar2 = this.model;
            if (cVar2 != null) {
                cVar2.f81935d.invoke(cta);
            }
        }
    }

    private final void setModel(c cVar) {
        this.model = cVar;
        if (cVar != null) {
            n(cVar);
        }
    }

    @NotNull
    public final FrameLayout getCameraPreviewContainer() {
        FrameLayout frameLayout = this.b.x;
        frameLayout.getClass();
        return frameLayout;
    }

    public final void l() {
        b bVar;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar;
        b bVar2;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar2;
        f2 f2Var = this.b;
        LinearLayout linearLayout = f2Var.w;
        linearLayout.getClass();
        androidx.work.impl.utils.a.q(linearLayout, false);
        DlsTextView dlsTextView = f2Var.z;
        dlsTextView.getClass();
        c cVar = this.model;
        a aVar3 = null;
        DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView, (cVar == null || (bVar2 = cVar.f81933a) == null || (aVar2 = bVar2.b) == null) ? null : aVar2.f81929a);
        c cVar2 = this.model;
        if (cVar2 != null && (bVar = cVar2.f81933a) != null && (aVar = bVar.b) != null) {
            aVar3 = aVar.f81930c;
        }
        setButtonData(aVar3);
    }

    public final void m() {
        b bVar;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar;
        b bVar2;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar2;
        f2 f2Var = this.b;
        LinearLayout linearLayout = f2Var.w;
        linearLayout.getClass();
        androidx.work.impl.utils.a.q(linearLayout, false);
        DlsTextView dlsTextView = f2Var.z;
        dlsTextView.getClass();
        c cVar = this.model;
        a aVar3 = null;
        DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView, (cVar == null || (bVar2 = cVar.f81933a) == null || (aVar2 = bVar2.f81932c) == null) ? null : aVar2.f81929a);
        c cVar2 = this.model;
        if (cVar2 != null && (bVar = cVar2.f81933a) != null && (aVar = bVar.f81932c) != null) {
            aVar3 = aVar.f81930c;
        }
        setButtonData(aVar3);
    }

    public final void n(c cVar) {
        b bVar;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar2;
        DlsTextView dlsTextView = this.b.z;
        dlsTextView.getClass();
        b bVar2 = cVar.f81933a;
        a aVar3 = null;
        DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView, (bVar2 == null || (aVar2 = bVar2.b) == null) ? null : aVar2.f81929a);
        c cVar2 = this.model;
        if (cVar2 != null && (bVar = cVar2.f81933a) != null && (aVar = bVar.b) != null) {
            aVar3 = aVar.f81930c;
        }
        setButtonData(aVar3);
    }

    public final void setDataModel2(c model) {
        setModel(model);
        if (model != null) {
            n(model);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m405getDataModel() {
        return this.model;
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
    }
}
