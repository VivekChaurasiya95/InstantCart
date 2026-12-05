package in.swiggy.dls.common_component_kit.radialfilterwidget.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dinersone.dineoutHalfCard.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.dls.common_component_kit.databinding.d;
import in.swiggy.dls.common_component_kit.model.n;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ArcLayoutManager;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/common_component_kit/radialfilterwidget/ui/RadialFiltersWidget;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/common_component_kit/model/n;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isVisible", "", "setBadge", "(Z)V", "getDataModel", "()Lin/swiggy/dls/common_component_kit/model/n;", "model", "setDataModel", "(Lin/swiggy/dls/common_component_kit/model/n;)V", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RadialFiltersWidget extends LinearLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f79747g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f79748a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f79749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f79750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f79751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f79752f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadialFiltersWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = d.B;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        d dVar = (d) z.s(layoutInflaterFrom, in.swiggy.dls.common_component_kit.e.dls_ck_widget_radial_filters, this, true, null);
        dVar.getClass();
        this.f79748a = dVar;
    }

    private final void setBadge(boolean isVisible) {
        d dVar = this.f79748a;
        if (!isVisible) {
            DlsTextView dlsTextView = dVar.w;
            dlsTextView.getClass();
            DoCkViewUtilsKt.gone$default(dlsTextView, false, 1, null);
            return;
        }
        int i2 = this.f79750d;
        if (i2 > 0) {
            dVar.w.setText(String.valueOf(i2));
            DlsTextView dlsTextView2 = dVar.w;
            dlsTextView2.getClass();
            DoCkViewUtilsKt.visible$default(dlsTextView2, false, 1, null);
        }
    }

    public final void a() {
        if (this.f79749c) {
            d dVar = this.f79748a;
            View view = dVar.x;
            view.getClass();
            DoCkViewUtilsKt.gone$default(view, false, 1, null);
            this.f79749c = false;
            RecyclerView recyclerView = dVar.A;
            recyclerView.getClass();
            recyclerView.animate().scaleX(0.7f).scaleY(0.7f).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AnticipateOvershootInterpolator()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(recyclerView, 20)).start();
            View view2 = dVar.z;
            view2.getClass();
            view2.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view2, 21)).start();
            d();
            setBadge(true);
        }
    }

    public final void b() {
        if (this.f79749c) {
            a();
        } else {
            this.f79749c = true;
            d dVar = this.f79748a;
            View view = dVar.x;
            view.getClass();
            DoCkViewUtilsKt.visible$default(view, false, 1, null);
            RecyclerView recyclerView = dVar.A;
            recyclerView.getClass();
            recyclerView.setVisibility(0);
            recyclerView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            recyclerView.setScaleX(0.7f);
            recyclerView.setScaleY(0.7f);
            recyclerView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setInterpolator(new OvershootInterpolator()).start();
            View view2 = dVar.z;
            view2.getClass();
            view2.setVisibility(0);
            view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view2.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            d();
            setBadge(false);
        }
        c();
    }

    public final void c() {
        d dVar = this.f79748a;
        dVar.w.setText(String.valueOf(this.f79750d));
        if (this.f79750d > 0) {
            DlsTextView dlsTextView = dVar.w;
            dlsTextView.getClass();
            DoCkViewUtilsKt.visible$default(dlsTextView, false, 1, null);
        } else {
            DlsTextView dlsTextView2 = dVar.w;
            dlsTextView2.getClass();
            DoCkViewUtilsKt.gone$default(dlsTextView2, false, 1, null);
        }
    }

    public final void d() {
        ToggleCrossView.IconState iconState;
        d dVar = this.f79748a;
        ToggleCrossView.IconState currentState = dVar.y.getCurrentState();
        ToggleCrossView toggleCrossView = dVar.y;
        currentState.getClass();
        int i2 = b.f79754a[currentState.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                iconState = this.f79750d > 0 ? ToggleCrossView.IconState.CHECKMARK : ToggleCrossView.IconState.TOGGLE;
            } else if (i2 != 3) {
                p.j();
                return;
            } else if (this.f79750d <= 0 || !this.f79749c) {
                iconState = this.f79749c ? ToggleCrossView.IconState.CLOSE : ToggleCrossView.IconState.TOGGLE;
            } else {
                iconState = ToggleCrossView.IconState.CHECKMARK;
            }
        } else if (this.f79750d > 0) {
            iconState = ToggleCrossView.IconState.CHECKMARK;
        } else {
            iconState = this.f79749c ? ToggleCrossView.IconState.CLOSE : ToggleCrossView.IconState.TOGGLE;
        }
        toggleCrossView.d(iconState);
    }

    public void setDataModel(n model) {
        this.b = model;
        Context context = getContext();
        context.getClass();
        ArcLayoutManager arcLayoutManager = new ArcLayoutManager(context);
        d dVar = this.f79748a;
        RecyclerView recyclerView = dVar.A;
        recyclerView.setLayoutManager(arcLayoutManager);
        n nVar = this.b;
        e eVar = nVar != null ? new e(nVar.f79675a, new a0(this, 27)) : null;
        this.f79751e = eVar;
        recyclerView.setAdapter(eVar);
        recyclerView.post(new in.swiggy.android.splashrevamped.helper.e(16, this, arcLayoutManager));
        final int i2 = 0;
        dVar.y.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.common_component_kit.radialfilterwidget.ui.a
            public final /* synthetic */ RadialFiltersWidget b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                RadialFiltersWidget radialFiltersWidget = this.b;
                switch (i3) {
                    case 0:
                        if (!radialFiltersWidget.f79752f) {
                            radialFiltersWidget.b();
                        }
                        break;
                    default:
                        int i4 = RadialFiltersWidget.f79747g;
                        radialFiltersWidget.b();
                        break;
                }
            }
        });
        final int i3 = 1;
        dVar.x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.common_component_kit.radialfilterwidget.ui.a
            public final /* synthetic */ RadialFiltersWidget b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                RadialFiltersWidget radialFiltersWidget = this.b;
                switch (i4) {
                    case 0:
                        if (!radialFiltersWidget.f79752f) {
                            radialFiltersWidget.b();
                        }
                        break;
                    default:
                        int i5 = RadialFiltersWidget.f79747g;
                        radialFiltersWidget.b();
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public n m357getDataModel() {
        return this.b;
    }

    public /* synthetic */ RadialFiltersWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
