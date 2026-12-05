package in.swiggy.dls.do_component_kit.dineout.rdp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.i;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.componentkit.util.ExpandCollapseDlsTextView;
import in.swiggy.dls.do_component_kit.databinding.o1;
import in.swiggy.dls.do_component_kit.g;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.w;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0018B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\rR(\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\r¨\u0006\u0019"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/rdp/ui/TextInfoWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/dineout/rdp/datamodel/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataModel", "", "setMapView", "(Lin/swiggy/dls/componentkit/dineout/rdp/datamodel/b;)V", "setMainImage", "model", "setCTA", "getDataModel", "()Lin/swiggy/dls/componentkit/dineout/rdp/datamodel/b;", "setDataModel", "value", "a", "Lin/swiggy/dls/componentkit/dineout/rdp/datamodel/b;", "setModel", "in/swiggy/android/imshoppinglist/databinding/f", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextInfoWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82773c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.componentkit.dineout.rdp.datamodel.b model;
    public final o1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInfoWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (o1) h.d(LayoutInflater.from(context), g.dls_ck_text_info_widget, this, true, null);
    }

    private final void setCTA(in.swiggy.dls.componentkit.dineout.rdp.datamodel.b model) {
        String str = model != null ? model.f80876e : null;
        o1 o1Var = this.b;
        if (str == null || StringsKt.T(str)) {
            ShapeableImageView shapeableImageView = o1Var.y;
            shapeableImageView.getClass();
            androidx.work.impl.utils.a.f(shapeableImageView, false);
            return;
        }
        if (model != null) {
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.d dVar = model.o;
            ShapeableImageView shapeableImageView2 = o1Var.y;
            ShapeableImageView shapeableImageView3 = o1Var.y;
            shapeableImageView2.setOnClickListener(new q(dVar, 16));
            shapeableImageView3.getClass();
            androidx.work.impl.utils.a.q(shapeableImageView3, false);
            e eVar = model.b;
            if (eVar == null) {
                shapeableImageView3.getClass();
                androidx.work.impl.utils.a.f(shapeableImageView3, false);
                return;
            }
            String strB = eVar.b.b(-1, -1, eVar.f45173a);
            in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
            shapeableImageView3.getClass();
            shapeableImageView3.getClass();
            gVar.a(strB, shapeableImageView3, new f(shapeableImageView3));
        }
    }

    private final void setMainImage(in.swiggy.dls.componentkit.dineout.rdp.datamodel.b dataModel) {
        e eVar;
        if (dataModel == null || (eVar = dataModel.f80873a) == null) {
            return;
        }
        o1 o1Var = this.b;
        View view = o1Var.f10142e;
        ShapeableImageView shapeableImageView = o1Var.A;
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_128dp);
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        String str = eVar.f45173a;
        if (str == null) {
            str = "";
        }
        String strB = hVar.b(dimensionPixelSize, o1Var.f10142e.getContext().getResources().getDisplayMetrics().widthPixels, str);
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        shapeableImageView.getClass();
        shapeableImageView.getClass();
        gVar.a(strB, shapeableImageView, new f(shapeableImageView));
    }

    private final void setMapView(final in.swiggy.dls.componentkit.dineout.rdp.datamodel.b dataModel) {
        Double dF;
        Double dF2;
        o1 o1Var = this.b;
        CardView cardView = o1Var.C;
        MapView mapView = o1Var.B;
        cardView.getClass();
        androidx.work.impl.utils.a.f(cardView, false);
        HashMap map = dataModel.f80878g;
        if (map != null) {
            String str = (String) map.get("showMap");
            String str2 = (String) map.get("lat");
            double dDoubleValue = (str2 == null || (dF2 = w.f(str2)) == null) ? 0.0d : dF2.doubleValue();
            String str3 = (String) map.get("lng");
            double dDoubleValue2 = (str3 == null || (dF = w.f(str3)) == null) ? 0.0d : dF.doubleValue();
            if (!Intrinsics.e(str, "true") || dDoubleValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dDoubleValue2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return;
            }
            mapView.b(null);
            mapView.f();
            final double d2 = dDoubleValue;
            final double d3 = dDoubleValue2;
            mapView.a(new i() { // from class: in.swiggy.dls.do_component_kit.dineout.rdp.ui.c
                @Override // com.google.android.gms.maps.i
                public final void a(com.google.android.gms.maps.g gVar) {
                    int i2 = TextInfoWidget.f82773c;
                    boolean z = dataModel.p;
                    TextInfoWidget textInfoWidget = this;
                    gVar.j(z ? MapStyleOptions.a(textInfoWidget.getContext(), in.swiggy.dls.do_component_kit.i.rdp_map_dark) : null);
                    LatLng latLng = new LatLng(d2, d3);
                    MarkerOptions markerOptions = new MarkerOptions();
                    markerOptions.f21236a = latLng;
                    gVar.b(markerOptions);
                    gVar.i(in.swiggy.android.utils.toolargetool.d.y(latLng, 15.0f));
                    CardView cardView2 = textInfoWidget.b.C;
                    cardView2.getClass();
                    androidx.work.impl.utils.a.q(cardView2, false);
                }
            });
        }
    }

    private final void setModel(in.swiggy.dls.componentkit.dineout.rdp.datamodel.b bVar) {
        CtaBlock ctaBlock;
        CtaBlock ctaBlock2;
        this.model = bVar;
        if (bVar != null) {
            in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c cVar = bVar.n;
            AdditionalInfo additionalInfo = bVar.f80881j;
            o1 o1Var = this.b;
            if (cVar != null) {
                Float f2 = cVar.f81732c;
                int iFloatValue = f2 != null ? (int) f2.floatValue() : o1Var.f10142e.getPaddingStart();
                Float f3 = cVar.f81731a;
                int iFloatValue2 = f3 != null ? (int) f3.floatValue() : o1Var.f10142e.getPaddingTop();
                Float f4 = cVar.f81733d;
                int iFloatValue3 = f4 != null ? (int) f4.floatValue() : o1Var.f10142e.getPaddingEnd();
                Float f5 = cVar.b;
                o1Var.f10142e.setPadding(iFloatValue, iFloatValue2, iFloatValue3, f5 != null ? (int) f5.floatValue() : o1Var.f10142e.getPaddingBottom());
            }
            DlsTextView dlsTextView = o1Var.F;
            dlsTextView.getClass();
            in.swiggy.android.menupage.fragment.g.z(dlsTextView, bVar.f80875d, true);
            DlsTextView dlsTextView2 = o1Var.x;
            dlsTextView2.getClass();
            in.swiggy.android.menupage.fragment.g.z(dlsTextView2, bVar.f80874c, true);
            o1Var.f10142e.setBackgroundColor(bVar.f80880i);
            setMainImage(this.model);
            setCTA(this.model);
            in.swiggy.dls.componentkit.dineout.rdp.datamodel.a aVar = bVar.f80884m;
            in.swiggy.android.blpathways.databinding.h hVar = o1Var.z;
            if (aVar != null) {
                ExpandCollapseDlsTextView expandCollapseDlsTextView = (ExpandCollapseDlsTextView) hVar.f30564c;
                expandCollapseDlsTextView.getClass();
                androidx.work.impl.utils.a.q(expandCollapseDlsTextView, false);
                expandCollapseDlsTextView.setMaxLines(aVar.b);
                in.swiggy.android.menupage.fragment.g.z(expandCollapseDlsTextView, aVar.f80870a, true);
                expandCollapseDlsTextView.setExpandOptionEllipsis(aVar.f80871c);
                expandCollapseDlsTextView.setCollapseOptionEllipsis(aVar.f80872d);
            } else {
                ExpandCollapseDlsTextView expandCollapseDlsTextView2 = (ExpandCollapseDlsTextView) hVar.f30564c;
                expandCollapseDlsTextView2.getClass();
                androidx.work.impl.utils.a.f(expandCollapseDlsTextView2, false);
            }
            List list = bVar.f80877f;
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                o1Var.E.setAdapter(new in.swiggy.android.fragments.outletTiming.a(list, 1));
            }
            View view = o1Var.D;
            view.getClass();
            view.setVisibility(bVar.f80879h ? 8 : 0);
            setMapView(bVar);
            String str = null;
            String str2 = (additionalInfo == null || (ctaBlock2 = additionalInfo.f81588g) == null) ? null : ctaBlock2.f81597a;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            DlsTextView dlsTextView3 = o1Var.w;
            dlsTextView3.getClass();
            androidx.work.impl.utils.a.q(dlsTextView3, false);
            if (additionalInfo != null && (ctaBlock = additionalInfo.f81588g) != null) {
                str = ctaBlock.f81597a;
            }
            dlsTextView3.setText(str);
            dlsTextView3.setOnClickListener(new q(bVar, 17));
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.dineout.rdp.datamodel.b model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.dineout.rdp.datamodel.b m440getDataModel() {
        return this.model;
    }
}
