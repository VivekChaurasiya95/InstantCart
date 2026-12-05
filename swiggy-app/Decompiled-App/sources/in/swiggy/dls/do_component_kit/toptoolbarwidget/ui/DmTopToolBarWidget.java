package in.swiggy.dls.do_component_kit.toptoolbarwidget.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.searchresults.guidedsearch.d;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.do_component_kit.databinding.z;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.model.a;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lin/swiggy/dls/do_component_kit/toptoolbarwidget/ui/DmTopToolBarWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataModel", "", "setupRequestButton", "(Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/c;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/c;", "model", "setDataModel", "value", "b", "Lin/swiggy/dls/do_component_kit/toptoolbarwidget/model/c;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DmTopToolBarWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f83251d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f83252a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public c model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f83253c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DmTopToolBarWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f83252a = (z) h.d(LayoutInflater.from(context), g.dls_ck_dm_top_toolbar, this, true, null);
        context.getClass();
        d dVar = new d();
        dVar.f64029a = context;
        this.f83253c = dVar;
    }

    private final void setModel(c cVar) {
        this.model = cVar;
        if (cVar != null) {
            setupRequestButton(cVar);
        }
    }

    private final void setupRequestButton(c dataModel) {
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        a aVar;
        z zVar = this.f83252a;
        zVar.y.setText(dataModel.f83238a);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp);
        in.swiggy.android.dls.imageloading.h hVar = dataModel.f83240d;
        c cVar = this.model;
        if (cVar == null || (aVar = cVar.b) == null || (str = aVar.f83236a) == null) {
            str = "";
        }
        String strB = hVar.b(dimensionPixelSize, dimensionPixelSize, str);
        c cVar2 = this.model;
        if (cVar2 != null && (gVar = cVar2.f83241e) != null) {
            AppCompatImageView appCompatImageView = zVar.w;
            appCompatImageView.getClass();
            gVar.a(strB, appCompatImageView, new in.swiggy.dls.componentkit.view.recycler.c(2));
        }
        zVar.x.setOnClickListener(new d0(13, dataModel, this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PopupWindow popupWindow = (PopupWindow) this.f83253c.b;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        setModel(null);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m467getDataModel() {
        return this.model;
    }

    public void setDataModel(c model) {
        setModel(model);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DmTopToolBarWidget(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DmTopToolBarWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
