package in.swiggy.android.feature.dbbpopup.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.databinding.d2;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/feature/dbbpopup/view/FYICrouton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/feature/dbbpopup/datamodel/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "model", "", "setUpText", "(Lin/swiggy/android/feature/dbbpopup/datamodel/e;)V", "getDataModel", "()Lin/swiggy/android/feature/dbbpopup/datamodel/e;", "setDataModel", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FYICrouton extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f48381d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2 f48382a;
    public in.swiggy.android.feature.dbbpopup.datamodel.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.feature.dbbpopup.view.utils.timer.a f48383c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FYICrouton(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = d2.C;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        d2 d2Var = (d2) z.s(layoutInflaterFrom, i.fyi_crouton, this, true, null);
        d2Var.getClass();
        this.f48382a = d2Var;
    }

    private final void setUpText(in.swiggy.android.feature.dbbpopup.datamodel.e model) throws JSONException {
        TextStyle textStyleL;
        DlsFont dlsFontZ;
        d2 d2Var = this.f48382a;
        DlsTextView dlsTextView = d2Var.z;
        DlsTextView dlsTextView2 = d2Var.z;
        dlsTextView.setText(model.f48313e.getTitle());
        TextInfoV2 textInfoV2 = model.f48313e;
        String color = textInfoV2.getColor();
        TextColor textColorC = (color == null || StringsKt.T(color)) ? null : in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
        if (textColorC == null) {
            textColorC = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        dlsTextView2.setTextColor(textColorC);
        LabelFont font = textInfoV2.getFont();
        if (font == null || (dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font, null)) == null || (textStyleL = in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ)) == null) {
            textStyleL = TextStyle.BODY2_MEDIUM;
        }
        dlsTextView2.setTextStyle(textStyleL);
        model.f48317i.invoke();
    }

    public final void l(boolean z) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.commonapp.d.slide_down);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(500L);
            animationLoadAnimation.setInterpolator(new AccelerateInterpolator());
            animationLoadAnimation.setAnimationListener(new d(this, z));
            startAnimation(animationLoadAnimation);
        }
    }

    public void setDataModel(in.swiggy.android.feature.dbbpopup.datamodel.e model) throws JSONException {
        if (model == null) {
            setVisibility(8);
            return;
        }
        int i2 = model.b;
        this.b = model;
        setUpText(model);
        d2 d2Var = this.f48382a;
        AppCompatImageView appCompatImageView = d2Var.B;
        DlsIcon dlsIcon = d2Var.y;
        AppCompatImageView appCompatImageView2 = d2Var.w;
        appCompatImageView.getLayoutParams().width = i2;
        AppCompatImageView appCompatImageView3 = d2Var.B;
        ViewGroup.LayoutParams layoutParams = appCompatImageView3.getLayoutParams();
        int i3 = model.f48311c;
        layoutParams.height = i3;
        in.swiggy.android.dls.imageloading.e eVar = model.f48310a;
        int i4 = 13;
        eVar.f45174c.a(eVar.b.b(i3, i2, eVar.f45173a), appCompatImageView3, new in.swiggy.android.commonapp.navigator.d(i4));
        ImageCard imageCard = d2Var.x;
        imageCard.getClass();
        in.swiggy.android.dls.imageloading.e eVar2 = model.f48312d;
        String str = eVar2.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = eVar2.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
        gVar.a(hVar.b(j4.d(imageCard, gVar, hVar, str).height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard, 22));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.commonapp.d.slide_up);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(500L);
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            animationLoadAnimation.setAnimationListener(new e(this));
            startAnimation(animationLoadAnimation);
        }
        in.swiggy.android.feature.dbbpopup.datamodel.d dVar = model.f48314f;
        if (dVar == null) {
            appCompatImageView2.setVisibility(8);
        } else {
            String str2 = dVar.f48305a;
            int i5 = dVar.f48307d;
            int i6 = dVar.f48308e;
            if (str2.length() == 0 || i5 == 0 || i6 == 0) {
                dlsIcon.setVisibility(8);
                appCompatImageView2.setVisibility(8);
            }
            appCompatImageView2.getLayoutParams().width = i5;
            appCompatImageView2.getLayoutParams().height = i6;
            dVar.f48306c.a(dVar.b.b(i6, i5, str2), appCompatImageView2, new in.swiggy.android.commonapp.navigator.a(i4));
            final int i7 = 1;
            appCompatImageView2.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.dbbpopup.view.c
                public final /* synthetic */ FYICrouton b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i8 = i7;
                    FYICrouton fYICrouton = this.b;
                    switch (i8) {
                        case 0:
                            int i9 = FYICrouton.f48381d;
                            fYICrouton.l(true);
                            break;
                        default:
                            int i10 = FYICrouton.f48381d;
                            fYICrouton.l(true);
                            break;
                    }
                }
            });
        }
        final int i8 = 0;
        dlsIcon.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.dbbpopup.view.c
            public final /* synthetic */ FYICrouton b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i8;
                FYICrouton fYICrouton = this.b;
                switch (i9) {
                    case 0:
                        int i10 = FYICrouton.f48381d;
                        fYICrouton.l(true);
                        break;
                    default:
                        int i11 = FYICrouton.f48381d;
                        fYICrouton.l(true);
                        break;
                }
            }
        });
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = new in.swiggy.android.feature.dbbpopup.view.utils.timer.a(TimeUnit.SECONDS.toMillis(model.f48316h), new FYICrouton$handleClose$2(0, this, FYICrouton.class, "onAutoClose", "onAutoClose()V", 0));
        aVar.b();
        this.f48383c = aVar;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.feature.dbbpopup.datamodel.e m298getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FYICrouton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FYICrouton(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FYICrouton(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ FYICrouton(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
