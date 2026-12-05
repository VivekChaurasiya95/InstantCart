package in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.h;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.m;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dish.dishviewmodels.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dochatbot.databinding.b;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.j;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.databinding.e1;
import in.swiggy.dls.do_component_kit.g;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lin/swiggy/dls/do_component_kit/digitalMenuMasthead/ui/DoMenuMastheadView;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/common_component_kit/model/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/common_component_kit/model/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/common_component_kit/model/j;)V", "setDataModel2", "value", "c", "Lin/swiggy/dls/common_component_kit/model/j;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoMenuMastheadView extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f82683d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f82684a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public j model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoMenuMastheadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f82684a = (e1) h.d(LayoutInflater.from(context), g.dls_ck_menu_masthead, this, true, null);
    }

    private final void setModel(j jVar) {
        Object next;
        Integer intOrNull;
        this.model = jVar;
        if (jVar != null) {
            String str = jVar.f79652a;
            in.swiggy.android.dls.imageloading.e eVar = jVar.b;
            e1 e1Var = this.f82684a;
            if (str == null || str.length() == 0) {
                e1Var.w.setVisibility(8);
            } else {
                e1Var.w.setText(str);
                e1Var.w.setVisibility(0);
            }
            View view = e1Var.y;
            LinearLayout linearLayout = e1Var.x;
            AppCompatImageView appCompatImageView = e1Var.A;
            DlsTextView dlsTextView = e1Var.w;
            ShapeableImageView shapeableImageView = e1Var.z;
            view.setVisibility(8);
            appCompatImageView.setVisibility(8);
            if (eVar != null) {
                String str2 = eVar.f45173a;
                appCompatImageView.setVisibility(0);
                e1Var.B.setVisibility(8);
                Iterator it = StringsKt__StringsKt.split$default(StringsKt.j0(str2 == null ? "" : str2, "?", ""), new String[]{"&"}, false, 0, 6, null).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!x.x((String) next, "lines=", false));
                String str3 = (String) next;
                String strJ0 = str3 != null ? StringsKt.j0(str3, "=", str3) : null;
                int iIntValue = ((strJ0 == null || (intOrNull = StringsKt.toIntOrNull(strJ0)) == null) ? 1 : intOrNull.intValue()) * jVar.f79655e.b;
                b bVar = new b(this, 28);
                if (str2 != null && (!StringsKt.T(str2))) {
                    ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                    layoutParams.width = -2;
                    layoutParams.height = iIntValue;
                    appCompatImageView.setLayoutParams(layoutParams);
                    eVar.f45174c.a(eVar.b.b(-1, -1, str2), appCompatImageView, bVar);
                }
            } else {
                a();
            }
            in.swiggy.android.dls.imageloading.e eVar2 = jVar.f79654d;
            if (eVar2 == null || eVar2.f45173a.length() == 0) {
                shapeableImageView.setVisibility(8);
                view.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = getResources().getDimensionPixelSize(d.dls_ck_dimen_8dp);
                }
                if (marginLayoutParams != null) {
                    dlsTextView.setLayoutParams(marginLayoutParams);
                }
            } else {
                shapeableImageView.setVisibility(8);
                view.setVisibility(8);
                shapeableImageView.post(new in.swiggy.android.splashrevamped.helper.e(24, this, jVar));
                CornerRadius cornerRadius = jVar.f79656f;
                if (cornerRadius != null) {
                    m mVar = new m();
                    Float f2 = cornerRadius.f79598a;
                    float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    mVar.h(f2 != null ? androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext()) : 0.0f);
                    Float f3 = cornerRadius.b;
                    mVar.j(f3 != null ? androidx.compose.ui.contentcapture.b.c(f3.floatValue(), getContext()) : 0.0f, 0);
                    Float f4 = cornerRadius.f79599c;
                    mVar.d(f4 != null ? androidx.compose.ui.contentcapture.b.c(f4.floatValue(), getContext()) : 0.0f);
                    Float f5 = cornerRadius.f79600d;
                    if (f5 != null) {
                        fC = androidx.compose.ui.contentcapture.b.c(f5.floatValue(), getContext());
                    }
                    mVar.f(fC);
                    shapeableImageView.setShapeAppearanceModel(mVar.a());
                    shapeableImageView.setClipToOutline(true);
                }
                ViewGroup.LayoutParams layoutParams3 = dlsTextView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
                }
                if (marginLayoutParams2 != null) {
                    dlsTextView.setLayoutParams(marginLayoutParams2);
                }
            }
            if (Intrinsics.e(jVar.f79657g, Boolean.TRUE)) {
                ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.bottomMargin = getContext().getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
                }
                if (marginLayoutParams3 != null) {
                    linearLayout.setLayoutParams(marginLayoutParams3);
                }
            }
            linearLayout.setOnClickListener(new q(this, 14));
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    public final void a() {
        boolean z;
        String str;
        e1 e1Var = this.f82684a;
        e1Var.A.setVisibility(8);
        DlsTextView dlsTextView = e1Var.B;
        j jVar = this.model;
        dlsTextView.setText(jVar != null ? jVar.f79653c : null);
        j jVar2 = this.model;
        dlsTextView.setTextColor(jVar2 != null ? jVar2.f79658h.equals(Boolean.TRUE) : false ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.COLOR_PRIMARY);
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            j jVar3 = this.model;
            marginLayoutParams.topMargin = jVar3 != null ? jVar3.f79658h.equals(Boolean.TRUE) : false ? getContext().getResources().getDimensionPixelSize(d.dls_ck_dimen_38dp) : getContext().getResources().getDimensionPixelSize(d.dls_ck_dimen_20dp);
        }
        if (marginLayoutParams != null) {
            dlsTextView.setLayoutParams(marginLayoutParams);
        }
        j jVar4 = this.model;
        if (jVar4 != null && (str = jVar4.f79653c) != null) {
            z = str.length() > 0;
        }
        if (z) {
            dlsTextView.getClass();
            in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
        } else {
            dlsTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
        }
    }

    public void setDataModel(@NotNull j model) {
        model.getClass();
        setModel(model);
    }

    public final void setDataModel2(j model) {
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m433getDataModel() {
        return this.model;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DoMenuMastheadView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DoMenuMastheadView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
