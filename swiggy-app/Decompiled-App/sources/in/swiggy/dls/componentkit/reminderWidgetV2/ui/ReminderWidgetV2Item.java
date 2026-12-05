package in.swiggy.dls.componentkit.reminderWidgetV2.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.work.impl.utils.a;
import com.google.android.material.card.MaterialCardView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.dls.common_component_kit.expirytimer.ui.ExpiryTimerView;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.model.c;
import in.swiggy.dls.componentkit.databinding.z1;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.CreativePosition;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.ReminderWidgetV2DataModel$ViewType;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.b;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b#\u0010\u001fR(\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010$\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b%\u0010&\"\u0004\b'\u0010\u0015R(\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b(\u0010)\"\u0004\b*\u0010\u001fR(\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b \u0010)\"\u0004\b+\u0010\u001fR(\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\"\u0010)\"\u0004\b,\u0010\u001fR(\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0016\u0010-\"\u0004\b.\u0010\u000eR(\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0018\u0010-\"\u0004\b/\u0010\u000eR(\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u0010-\"\u0004\b0\u0010\u000e¨\u00061"}, d2 = {"Lin/swiggy/dls/componentkit/reminderWidgetV2/ui/ReminderWidgetV2Item;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/reminderWidgetV2/datamodels/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "", "setProductImageUrl", "(Lin/swiggy/android/dls/imageloading/e;)V", "setHeaderImageUrl", "setCtaMetaImageUrl", "getDataModel", "()Lin/swiggy/dls/componentkit/reminderWidgetV2/datamodels/d;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/reminderWidgetV2/datamodels/d;)V", "productImageData", "setProductImageValue", "headerImageData", "setHeaderImageDataValue", "ctaMetaImageData", "setCtaMetaImageDataValue", "Lin/swiggy/android/dls/textview/TextColor;", "headerTitleTextColor", "setHeaderTitleColorValue", "(Lin/swiggy/android/dls/textview/TextColor;)V", "subTitleColor", "setSubTitleColorValue", "ctaTextColor", "setLeftCtaTextColor", "value", "b", "Lin/swiggy/dls/componentkit/reminderWidgetV2/datamodels/d;", "setModel", "headerTitleColor", "Lin/swiggy/android/dls/textview/TextColor;", "setHeaderTitleColor", "setSubTitleColor", "setCtaTextColor", "Lin/swiggy/android/dls/imageloading/e;", "setProductImageData", "setHeaderImageData", "setCtaMetaImageData", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReminderWidgetV2Item extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z1 f81745a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public d model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderWidgetV2Item(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f81745a = (z1) h.d(LayoutInflater.from(context), i.dls_ck_reminder_widget_v2, this, true, null);
    }

    private final void setCtaMetaImageData(e eVar) {
        if (eVar != null) {
            setCtaMetaImageUrl(eVar);
        }
    }

    private final void setCtaMetaImageUrl(e imageData) {
        String strB = imageData.b.b(0, 0, imageData.f45173a);
        boolean zT = StringsKt.T(strB);
        z1 z1Var = this.f81745a;
        if (zT) {
            AppCompatImageView appCompatImageView = z1Var.z;
            appCompatImageView.getClass();
            a.f(appCompatImageView, false);
            return;
        }
        AppCompatImageView appCompatImageView2 = z1Var.z;
        appCompatImageView2.getClass();
        a.q(appCompatImageView2, false);
        g gVar = imageData.f45174c;
        AppCompatImageView appCompatImageView3 = z1Var.z;
        appCompatImageView3.getClass();
        gVar.a(strB, appCompatImageView3, new f(this, 23));
    }

    private final void setCtaTextColor(TextColor textColor) {
        if (textColor != null) {
            this.f81745a.F.setTextColor(textColor);
        }
    }

    private final void setHeaderImageData(e eVar) {
        if (eVar != null) {
            setHeaderImageUrl(eVar);
        }
    }

    private final void setHeaderImageUrl(e imageData) {
        z1 z1Var = this.f81745a;
        int dimensionPixelSize = z1Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
        String strB = imageData.b.b(z1Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp), dimensionPixelSize, imageData.f45173a);
        int length = strB.length();
        AppCompatImageView appCompatImageView = z1Var.B;
        if (length == 0) {
            appCompatImageView.getClass();
            a.f(appCompatImageView, false);
        } else {
            appCompatImageView.getClass();
            a.q(appCompatImageView, false);
        }
        g gVar = imageData.f45174c;
        appCompatImageView.getClass();
        gVar.a(strB, appCompatImageView, new a0(this, 13));
    }

    private final void setHeaderTitleColor(TextColor textColor) {
        if (textColor != null) {
            this.f81745a.C.setTextColor(textColor);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    private final void setModel(d dVar) {
        String str;
        ThemeType themeType;
        ?? r3;
        ?? r8;
        this.model = dVar;
        if (dVar != null) {
            CreativePosition creativePosition = dVar.f81736d;
            ExpiryTimerDataModel expiryTimerDataModel = dVar.f81742j;
            in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.a aVar = dVar.f81734a;
            b bVar = aVar.f81721e;
            String str2 = aVar.f81718a;
            boolean z = creativePosition == CreativePosition.POSITION_BOTTOM_RIGHT;
            z1 z1Var = this.f81745a;
            ConstraintLayout constraintLayout = z1Var.D;
            ?? r12 = z1Var.x;
            AppCompatImageView appCompatImageView = z1Var.y;
            AppCompatImageView appCompatImageView2 = z1Var.G;
            ExpiryTimerView expiryTimerView = z1Var.A;
            MaterialCardView materialCardView = z1Var.w;
            ConstraintLayout constraintLayout2 = z1Var.E;
            boolean z2 = z;
            DlsTextView dlsTextView = z1Var.H;
            DlsTextView dlsTextView2 = z1Var.C;
            DlsTextView dlsTextView3 = z1Var.F;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            int color = -1;
            layoutParams.height = dVar.f81740h ? -1 : -2;
            z1Var.D.setLayoutParams(layoutParams);
            dlsTextView2.setText(str2);
            TextStyleV2 textStyleV2 = bVar.f81728c;
            if (textStyleV2 != null) {
                dlsTextView2.setTextStyleV2(textStyleV2);
            }
            dlsTextView.setText(aVar.b);
            TextStyleV2 textStyleV3 = bVar.f81730e;
            if (textStyleV3 != null) {
                dlsTextView.setTextStyleV2(textStyleV3);
            }
            c cVar = aVar.f81724h;
            String str3 = cVar.b;
            String str4 = cVar.f79612a;
            if (str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
                constraintLayout2.setVisibility(0);
                dlsTextView3.setText(str3);
                dlsTextView3.setOnClickListener(new d0(3, this, dVar));
            } else if (str2 == null || str2.length() == 0 || z2 || (str = aVar.f81719c.b) == null) {
                constraintLayout2.setVisibility(8);
            } else {
                dlsTextView3.setText(str);
                constraintLayout2.setVisibility(0);
            }
            d dVar2 = this.model;
            if (dVar2 == null || (themeType = dVar2.f81744l) == null) {
                themeType = ThemeType.DEFAULT;
            }
            if (dVar.f81743k == ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_COMPACT) {
                materialCardView.setStrokeWidth(kotlin.math.c.b(getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp)));
            }
            if (dVar.f81741i) {
                materialCardView.setStrokeColor(dVar.f81738f);
            }
            dlsTextView2.C(themeType);
            dlsTextView.C(themeType);
            dlsTextView3.C(themeType);
            String str5 = dVar.f81737e;
            if (str5 != null) {
                try {
                    color = Color.parseColor(str5);
                } catch (Exception unused) {
                }
                materialCardView.setCardBackgroundColor(color);
            }
            if (creativePosition == CreativePosition.POSITION_BOTTOM_RIGHT) {
                appCompatImageView2.setVisibility(8);
                r3 = 0;
                appCompatImageView.setVisibility(0);
            } else {
                r3 = 0;
                appCompatImageView2.setVisibility(0);
                appCompatImageView.setVisibility(8);
            }
            if ((expiryTimerDataModel != null ? Intrinsics.e(expiryTimerDataModel.f79608f, Boolean.TRUE) : r3) != 0) {
                expiryTimerView.getClass();
                a.q(expiryTimerView, r3);
                expiryTimerView.setDataModel(expiryTimerDataModel);
            } else {
                expiryTimerView.getClass();
                a.f(expiryTimerView, r3);
                expiryTimerView.setExpiryTimerDataModel(null);
            }
            if (Intrinsics.e(aVar.f81725i, Boolean.TRUE)) {
                r12.setVisibility(8);
            } else {
                r12.setVisibility(r3);
                r12.setImageTintList(ColorStateList.valueOf(aVar.f81726j));
            }
            appCompatImageView2.getClass();
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            Resources resources = getContext().getResources();
            d dVar3 = this.model;
            if (dVar3 == null) {
                r8 = r3;
            } else {
                if ((dVar3.f81743k == ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_COMPACT ? 1 : r3) == 1) {
                    r8 = 1;
                } else {
                    r8 = r3;
                }
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(r8 != 0 ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_64dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_78dp);
            layoutParams2.width = dimensionPixelSize;
            layoutParams2.height = dimensionPixelSize;
            appCompatImageView2.setLayoutParams(layoutParams2);
        }
    }

    private final void setProductImageData(e eVar) {
        if (eVar != null) {
            setProductImageUrl(eVar);
        }
    }

    private final void setProductImageUrl(e imageData) {
        AppCompatImageView appCompatImageView;
        String strB = imageData.b.b(0, 0, imageData.f45173a);
        boolean zT = StringsKt.T(strB);
        z1 z1Var = this.f81745a;
        if (zT) {
            z1Var.y.setVisibility(8);
            z1Var.G.setVisibility(8);
            return;
        }
        d dVar = this.model;
        if ((dVar != null ? dVar.f81736d : null) == CreativePosition.POSITION_BOTTOM_RIGHT) {
            appCompatImageView = z1Var.y;
            appCompatImageView.getClass();
        } else {
            appCompatImageView = z1Var.G;
            appCompatImageView.getClass();
        }
        imageData.f45174c.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(29));
    }

    private final void setSubTitleColor(TextColor textColor) {
        if (textColor != null) {
            this.f81745a.H.setTextColor(textColor);
        }
    }

    public final void setCtaMetaImageDataValue(e ctaMetaImageData) {
        setCtaMetaImageData(ctaMetaImageData);
    }

    public void setDataModel(@NotNull d model) {
        model.getClass();
        setModel(model);
    }

    public final void setHeaderImageDataValue(e headerImageData) {
        setHeaderImageData(headerImageData);
    }

    public final void setHeaderTitleColorValue(TextColor headerTitleTextColor) {
        setHeaderTitleColor(headerTitleTextColor);
    }

    public final void setLeftCtaTextColor(TextColor ctaTextColor) {
        setCtaTextColor(ctaTextColor);
    }

    public final void setProductImageValue(e productImageData) {
        setProductImageData(productImageData);
    }

    public final void setSubTitleColorValue(TextColor subTitleColor) {
        setSubTitleColor(subTitleColor);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public d m400getDataModel() {
        return this.model;
    }
}
