package in.swiggy.dls.componentkit.eatapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.u1;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.eatapp.datamodel.a;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/eatapp/DynamicBanner;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/eatapp/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/eatapp/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/eatapp/datamodel/a;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource"})
public final class DynamicBanner extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f80893a;
    public a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicBanner(Context context, AttributeSet attributeSet) {
        int i2;
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(i.dls_ck_dyanamic_banner, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = g.background_image;
        AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewInflate, i3);
        if (appCompatImageView != null) {
            i3 = g.cta_text;
            DlsTextView dlsTextView = (DlsTextView) c.u(viewInflate, i3);
            if (dlsTextView != null) {
                i3 = g.cv_thumbnail;
                LinearLayout linearLayout = (LinearLayout) c.u(viewInflate, i3);
                if (linearLayout != null) {
                    i3 = g.dynamic_banner_card_view;
                    CardView cardView = (CardView) c.u(viewInflate, i3);
                    if (cardView != null) {
                        i3 = g.icon;
                        ImageView imageView = (ImageView) c.u(viewInflate, i3);
                        if (imageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                            i3 = g.subtitle;
                            DlsTextView dlsTextView2 = (DlsTextView) c.u(viewInflate, i3);
                            if (dlsTextView2 != null) {
                                i3 = g.text;
                                DlsTextView dlsTextView3 = (DlsTextView) c.u(viewInflate, i3);
                                if (dlsTextView3 != null) {
                                    i3 = g.thumbnail;
                                    ImageView imageView2 = (ImageView) c.u(viewInflate, i3);
                                    if (imageView2 != null) {
                                        i3 = g.title;
                                        DlsTextView dlsTextView4 = (DlsTextView) c.u(viewInflate, i3);
                                        if (dlsTextView4 != null) {
                                            this.f80893a = new b0(constraintLayout, appCompatImageView, dlsTextView, linearLayout, cardView, imageView, dlsTextView2, dlsTextView3, imageView2, dlsTextView4);
                                            TypedValue typedValue = new TypedValue();
                                            if (!getContext().getTheme().resolveAttribute(f.canvasSecondary, typedValue, true) || 28 > (i2 = typedValue.type) || i2 >= 32) {
                                                return;
                                            }
                                            cardView.setCardBackgroundColor(typedValue.data);
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                cardView.setOutlineAmbientShadowColor(typedValue.data);
                                                cardView.setOutlineSpotShadowColor(typedValue.data);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        throw null;
    }

    public static void l(String str, DlsTextView dlsTextView, TextStyleV2 textStyleV2, TextColor textColor, TextColor textColor2) {
        dlsTextView.getClass();
        textColor.getClass();
        textColor2.getClass();
        if (str.length() <= 0) {
            dlsTextView.setVisibility(8);
            return;
        }
        dlsTextView.setText(str);
        dlsTextView.z(textColor, textColor2);
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: merged with bridge method [inline-methods] */
    public a m365getDataModel() {
        a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("model");
        throw null;
    }

    public final void m(ImageView imageView, e eVar, boolean z) {
        b0 b0Var = this.f80893a;
        eVar.f45174c.a(eVar.b.b(imageView.equals((ImageView) b0Var.f79032i) ? -1 : imageView.getHeight(), imageView.equals((ImageView) b0Var.f79032i) ? -1 : imageView.getWidth(), eVar.f45173a), imageView, new u1(imageView, z, this));
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.b = model;
        b0 b0Var = this.f80893a;
        ImageView imageView = (ImageView) b0Var.f79029f;
        ImageView imageView2 = (ImageView) b0Var.f79032i;
        m(imageView, model.f80896d, true);
        a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("model");
            throw null;
        }
        DoTextInfoV2 doTextInfoV2 = aVar.f80894a;
        String str = doTextInfoV2.f79601a;
        if (str == null) {
            str = "";
        }
        DlsTextView dlsTextView = (DlsTextView) b0Var.f79033j;
        if (aVar == null) {
            Intrinsics.l("model");
            throw null;
        }
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        TextColor textColor = doTextInfoV2.b;
        TextColor textColor2 = textColor == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor;
        if (textColor == null) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        }
        l(str, dlsTextView, textStyleV2, textColor2, textColor);
        a aVar2 = this.b;
        if (aVar2 == null) {
            Intrinsics.l("model");
            throw null;
        }
        DoTextInfoV2 doTextInfoV3 = aVar2.b;
        String str2 = doTextInfoV3.f79601a;
        if (str2 == null) {
            str2 = "";
        }
        DlsTextView dlsTextView2 = (DlsTextView) b0Var.f79031h;
        if (aVar2 == null) {
            Intrinsics.l("model");
            throw null;
        }
        TextStyleV2 textStyleV3 = doTextInfoV3.f79602c;
        TextColor textColor3 = doTextInfoV3.b;
        TextColor textColor4 = textColor3 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor3;
        if (textColor3 == null) {
            textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        }
        l(str2, dlsTextView2, textStyleV3, textColor4, textColor3);
        a aVar3 = this.b;
        if (aVar3 == null) {
            Intrinsics.l("model");
            throw null;
        }
        DoTextInfoV2 doTextInfoV4 = aVar3.f80895c;
        String str3 = doTextInfoV4.f79601a;
        if (str3 == null) {
            str3 = "";
        }
        DlsTextView dlsTextView3 = (DlsTextView) b0Var.f79030g;
        if (aVar3 == null) {
            Intrinsics.l("model");
            throw null;
        }
        TextStyleV2 textStyleV4 = doTextInfoV4.f79602c;
        TextColor textColor5 = doTextInfoV4.b;
        TextColor textColor6 = textColor5 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor5;
        if (textColor5 == null) {
            textColor5 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        }
        l(str3, dlsTextView3, textStyleV4, textColor6, textColor5);
        a aVar4 = this.b;
        if (aVar4 == null) {
            Intrinsics.l("model");
            throw null;
        }
        DoTextInfoV2 doTextInfoV5 = aVar4.f80898f;
        String str4 = doTextInfoV5.f79601a;
        String str5 = str4 != null ? str4 : "";
        DlsTextView dlsTextView4 = b0Var.f79026c;
        if (aVar4 == null) {
            Intrinsics.l("model");
            throw null;
        }
        TextStyleV2 textStyleV5 = doTextInfoV5.f79602c;
        TextColor textColor7 = doTextInfoV5.b;
        TextColor textColor8 = textColor7 == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor7;
        if (textColor7 == null) {
            textColor7 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        }
        l(str5, dlsTextView4, textStyleV5, textColor8, textColor7);
        a aVar5 = this.b;
        if (aVar5 == null) {
            Intrinsics.l("model");
            throw null;
        }
        String str6 = aVar5.f80899g.f45173a;
        if (str6 == null || str6.length() == 0) {
            imageView2.setImageDrawable(null);
            imageView2.setVisibility(4);
            ((LinearLayout) b0Var.f79028e).setVisibility(4);
        } else {
            a aVar6 = this.b;
            if (aVar6 == null) {
                Intrinsics.l("model");
                throw null;
            }
            m(imageView2, aVar6.f80899g, false);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) b0Var.b;
        a aVar7 = this.b;
        if (aVar7 != null) {
            m(appCompatImageView, aVar7.f80897e, false);
        } else {
            Intrinsics.l("model");
            throw null;
        }
    }
}
