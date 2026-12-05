package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/MaxSaverPrice;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/a0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "model", "", "setLockedData", "(Lin/swiggy/dls/im/componentkit/items/a0;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/a0;", "setDataModel", "Lin/swiggy/dls/im/componentkit/databinding/e;", "a", "Lin/swiggy/dls/im/componentkit/databinding/e;", "getBinding", "()Lin/swiggy/dls/im/componentkit/databinding/e;", CLConstants.CRED_TYPE_BINDING, "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class MaxSaverPrice extends ConstraintLayout implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.dls.im.componentkit.databinding.e binding;
    public a0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxSaverPrice(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_max_saver_price, this);
        int i3 = in.swiggy.dls.im.componentkit.d.divider;
        View viewU = com.facebook.appevents.c.u(this, i3);
        if (viewU != null) {
            i3 = in.swiggy.dls.im.componentkit.d.max_saver_background;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i3);
            if (imageView != null) {
                i3 = in.swiggy.dls.im.componentkit.d.max_saver_lock;
                ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(this, i3);
                if (imageView2 != null) {
                    i3 = in.swiggy.dls.im.componentkit.d.max_saver_price;
                    TextView textView = (TextView) com.facebook.appevents.c.u(this, i3);
                    if (textView != null) {
                        i3 = in.swiggy.dls.im.componentkit.d.tag_line_bottom;
                        TextView textView2 = (TextView) com.facebook.appevents.c.u(this, i3);
                        if (textView2 != null) {
                            i3 = in.swiggy.dls.im.componentkit.d.tag_line_top;
                            TextView textView3 = (TextView) com.facebook.appevents.c.u(this, i3);
                            if (textView3 != null) {
                                this.binding = new in.swiggy.dls.im.componentkit.databinding.e(this, viewU, imageView, imageView2, textView, textView2, textView3);
                                return;
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    private final void setLockedData(a0 model) {
        in.swiggy.dls.im.componentkit.databinding.e eVar = this.binding;
        eVar.f83636d.setVisibility(0);
        TextView textView = eVar.f83639g;
        String string = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_locked_tagline_top);
        string.getClass();
        String upperCase = string.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        textView.setText(upperCase);
        eVar.f83638f.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, Integer.valueOf(model.b)));
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        a0 a0Var = this.b;
        if (a0Var == null || !a0Var.f83756h) {
            if (!z) {
                if (a0Var != null) {
                    setLockedData(a0Var);
                    return;
                }
                return;
            }
            in.swiggy.dls.im.componentkit.databinding.e eVar = this.binding;
            eVar.f83636d.setVisibility(8);
            TextView textView = eVar.f83639g;
            String string = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_unlocked_tagline_top);
            string.getClass();
            Locale locale = Locale.ROOT;
            String upperCase = string.toUpperCase(locale);
            upperCase.getClass();
            textView.setText(upperCase);
            TextView textView2 = eVar.f83638f;
            String string2 = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_unlocked_tagline_bottom);
            string2.getClass();
            String upperCase2 = string2.toUpperCase(locale);
            upperCase2.getClass();
            textView2.setText(upperCase2);
        }
    }

    @NotNull
    public final in.swiggy.dls.im.componentkit.databinding.e getBinding() {
        return this.binding;
    }

    public final void l(int i2) {
        float dimension;
        in.swiggy.dls.im.componentkit.databinding.e eVar = this.binding;
        eVar.f83637e.setTextAppearance((i2 < 0 || i2 >= 1000) ? in.swiggy.android.dls.q.TextAppearance_Swiggy_Body3_Bold : in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice);
        if (i2 < 0 || i2 >= 1000) {
            dimension = (1000 > i2 || i2 >= 10000) ? getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) : getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        } else {
            dimension = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
        }
        int i3 = (int) dimension;
        ImageView imageView = eVar.f83636d;
        boolean z = imageView.getLayoutParams().width == i3;
        boolean z2 = imageView.getLayoutParams().height == i3;
        if (z && z2) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (!z) {
            layoutParams.width = i3;
        }
        if (!z2) {
            layoutParams.height = i3;
        }
        imageView.setLayoutParams(layoutParams);
    }

    public void setDataModel(@NotNull a0 model) {
        model.getClass();
        this.b = model;
        boolean z = model.f83754f;
        int i2 = model.f83750a;
        if (z) {
            l(i2);
        }
        if (model.f83753e || model.f83755g) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.0f);
            ColorMatrix colorMatrix2 = new ColorMatrix();
            colorMatrix2.setScale(1.0f, 1.0f, 1.0f, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            Paint paint = new Paint();
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            setLayerType(2, paint);
        } else {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            colorMatrix3.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ColorMatrix colorMatrix4 = new ColorMatrix();
            colorMatrix4.setScale(1.0f, 1.0f, 1.0f, 0.5f);
            colorMatrix3.postConcat(colorMatrix4);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
            setLayerType(2, paint2);
        }
        boolean z2 = model.f83756h;
        in.swiggy.dls.im.componentkit.databinding.e eVar = this.binding;
        if (!z2) {
            setBackgroundResource(0);
            eVar.f83635c.setVisibility(0);
            eVar.f83636d.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_max_saver_locked);
            TextView textView = eVar.f83637e;
            textView.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice);
            eVar.f83639g.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_Top);
            eVar.f83638f.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_Bottom);
            eVar.b.setBackgroundColor(getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_color_instarush_divider));
            eVar.f83635c.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_max_saver_background);
            textView.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, Integer.valueOf(i2)));
            b(model.f83752d);
            return;
        }
        setBackgroundResource(in.swiggy.dls.im.componentkit.c.im_ck_instarush_background);
        ImageView imageView = eVar.f83635c;
        View view = eVar.b;
        TextView textView2 = eVar.f83638f;
        TextView textView3 = eVar.f83639g;
        imageView.setVisibility(8);
        ImageView imageView2 = eVar.f83636d;
        imageView2.setVisibility(0);
        imageView2.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_deal_rush_tag_icon);
        l(i2);
        TextView textView4 = eVar.f83637e;
        textView4.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, Integer.valueOf(i2)));
        String str = model.f83757i;
        if (str == null || StringsKt.T(str)) {
            textView3.setVisibility(8);
            textView2.setVisibility(8);
            view.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            textView3.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_instarush_only_till));
            textView2.setVisibility(0);
            textView2.setText(str);
            view.setVisibility(0);
        }
        textView3.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_instarush_only_till));
        textView3.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_Top);
        Typeface typefaceA = androidx.core.content.res.m.a(getContext(), in.swiggy.android.dls.j.gilroy_black);
        if (typefaceA != null) {
            textView3.setTypeface(typefaceA);
        }
        int color = getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_color_instarush);
        int iE = androidx.core.graphics.b.e(color, 191);
        textView4.setTextColor(color);
        textView3.setTextColor(iE);
        textView2.setTextColor(iE);
        view.setBackgroundColor(iE);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a0 m474getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxSaverPrice(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxSaverPrice(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MaxSaverPrice(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
