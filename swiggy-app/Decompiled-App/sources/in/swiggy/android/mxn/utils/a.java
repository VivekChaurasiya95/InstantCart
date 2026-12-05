package in.swiggy.android.mxn.utils;

import androidx.camera.core.impl.utils.executor.i;
import com.swiggy.gandalf.widgets.v2.SuperButtonLoaderType;
import com.swiggy.gandalf.widgets.v2.SuperButtonState;
import com.swiggy.gandalf.widgets.v2.SuperButtonType;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.superbutton.i0;
import in.swiggy.android.dls.compose.superbutton.j;
import in.swiggy.android.dls.compose.superbutton.k;
import in.swiggy.android.dls.compose.superbutton.l;
import in.swiggy.android.dls.compose.superbutton.m;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.x;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final in.swiggy.android.dls.compose.superbutton.f a(SuperButtonState superButtonState) {
        superButtonState.getClass();
        if (Intrinsics.e(superButtonState, SuperButtonState.SUPER_BUTTON_STATE_DISABLED.INSTANCE)) {
            return in.swiggy.android.dls.compose.superbutton.d.f44487a;
        }
        Intrinsics.e(superButtonState, SuperButtonState.SUPER_BUTTON_STATE_ENABLED.INSTANCE);
        return in.swiggy.android.dls.compose.superbutton.e.f44492a;
    }

    public static final in.swiggy.android.foodcartcommons.services.c b(SuperButtonType superButtonType) {
        superButtonType.getClass();
        if (!superButtonType.equals(SuperButtonType.SUPER_BUTTON_TYPE_PRIMARY.INSTANCE)) {
            if (superButtonType.equals(SuperButtonType.SUPER_BUTTON_TYPE_SECONDARY.INSTANCE)) {
                return l.b;
            }
            if (superButtonType.equals(SuperButtonType.SUPER_BUTTON_TYPE_TERTIARY_HIGH.INSTANCE)) {
                return new m(h0.f44508c);
            }
            if (superButtonType.equals(SuperButtonType.SUPER_BUTTON_TYPE_TERTIARY_LOW.INSTANCE)) {
                return new m(i0.f44510c);
            }
            if (superButtonType.equals(SuperButtonType.SUPER_BUTTON_TYPE_POSITIVE.INSTANCE)) {
                return j.b;
            }
        }
        return k.b;
    }

    public static final x c(SuperButtonLoaderType superButtonLoaderType) {
        superButtonLoaderType.getClass();
        return Intrinsics.e(superButtonLoaderType, SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INDEFINITE.INSTANCE) ? v.f44518a : w.f44519a;
    }

    public static final DoTextInfoV2 d(TextInfoV2 textInfoV2) {
        String title;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        String title2;
        TextStyleV2 textStyleV2L0 = null;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(textInfoV2 != null ? textInfoV2.getColor() : null, "text_color_high_emphasis");
        boolean zV0 = (textInfoV2 == null || (title2 = textInfoV2.getTitle()) == null) ? false : com.google.android.play.core.appupdate.b.v0(title2);
        if (textInfoV2 != null && (font = textInfoV2.getFont()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) != null) {
            textStyleV2L0 = i.l0(dlsFontV2B0);
        }
        if (textInfoV2 == null || (title = textInfoV2.getTitle()) == null) {
            title = "";
        }
        return new DoTextInfoV2(title, textColorC, textStyleV2L0, zV0);
    }
}
