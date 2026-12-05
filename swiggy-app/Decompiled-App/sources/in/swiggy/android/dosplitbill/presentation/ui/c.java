package in.swiggy.android.dosplitbill.presentation.ui;

import android.graphics.Color;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.databinding.ObservableBoolean;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import in.swiggy.android.listingkit.interfaces.t;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.track.v4.data.trackactions.l;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.grid.open.item.v4.compose.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47306a;

    public /* synthetic */ c(int i2) {
        this.f47306a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f47306a) {
            case 0:
                ((Integer) obj2).getClass();
                e.c((m) obj, j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                e.d((m) obj, j.t(1));
                return Unit.f87273a;
            case 2:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                t tVar = (t) obj2;
                tVar.getClass();
                if (toolTipTargetData != null) {
                    tVar.a0();
                }
                return Unit.f87273a;
            case 3:
                ToolTipTargetData toolTipTargetData2 = (ToolTipTargetData) obj;
                t tVar2 = (t) obj2;
                tVar2.getClass();
                if (toolTipTargetData2 != null) {
                    try {
                        tVar2.a0();
                    } catch (Throwable th) {
                        w.k(th);
                    }
                    break;
                }
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.v((m) obj, j.t(1));
                return Unit.f87273a;
            case 5:
                in.swiggy.android.commonapp.navigator.e eVar = VoiceSearchHalfCardFragment.m2;
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case 6:
                in.swiggy.android.commonapp.navigator.e eVar2 = VoiceSearchHalfCardFragment.m2;
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case 7:
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case 8:
                ObservableBoolean observableBoolean = (ObservableBoolean) obj;
                androidx.databinding.m mVar = (androidx.databinding.m) obj2;
                observableBoolean.getClass();
                mVar.getClass();
                observableBoolean.y3(mVar);
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                d0.e((m) obj, j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                d0.b((m) obj, j.t(1));
                return Unit.f87273a;
            case 11:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.instamart.discovery.landing.compose.screen.e eVar3 = (in.swiggy.android.instamart.discovery.landing.compose.screen.e) obj2;
                eVar3.getClass();
                return iIntValue + ":" + eVar3.f53655a;
            case 12:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar2;
                if (!i0Var.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 13:
                String str = (String) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                str.getClass();
                return g.m(iIntValue3, 0, 416, BusinessLine.Instamart, str, false, true, false, false);
            case 14:
                ((Integer) obj).intValue();
                ((Integer) obj2).intValue();
                return Unit.f87273a;
            case 15:
                ((Boolean) obj).booleanValue();
                ((Long) obj2).longValue();
                return Unit.f87273a;
            case 16:
                ToolTipTargetData toolTipTargetData3 = (ToolTipTargetData) obj;
                t tVar3 = (t) obj2;
                tVar3.getClass();
                if (toolTipTargetData3 != null) {
                    tVar3.a0();
                }
                return Unit.f87273a;
            case 17:
                ((Boolean) obj).booleanValue();
                ((Long) obj2).longValue();
                return Unit.f87273a;
            case 18:
                String str2 = (String) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (str2 != null) {
                    try {
                        iIntValue4 = Color.parseColor(str2);
                        break;
                    } catch (Exception unused) {
                    }
                }
                return Integer.valueOf(iIntValue4);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Integer.valueOf(com.facebook.appevents.internal.e.Q((String) obj, ((Integer) obj2).intValue()));
            case 20:
                String str3 = (String) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (str3 != null) {
                    try {
                        iIntValue5 = Color.parseColor(str3);
                        break;
                    } catch (Exception unused2) {
                    }
                }
                return Integer.valueOf(iIntValue5);
            case 21:
                return Unit.f87273a;
            case 22:
                int iIntValue6 = ((Integer) obj).intValue();
                h0 h0Var = (h0) obj2;
                h0Var.getClass();
                c2 c2Var = (c2) h0Var.f69889a.getValue();
                c2Var.getClass();
                return iIntValue6 + ":" + c2Var.k();
            case 23:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                return Unit.f87273a;
            case 24:
                int iIntValue7 = ((Integer) obj).intValue();
                l lVar = (l) obj2;
                lVar.getClass();
                return lVar.getClass().getName() + iIntValue7;
            case 25:
                ((Integer) obj).intValue();
                ((String) obj2).getClass();
                return Boolean.FALSE;
            case 26:
                ((Integer) obj).intValue();
                ((String) obj2).getClass();
                return Boolean.FALSE;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case 28:
                ((Integer) obj).intValue();
                ((Integer) obj2).intValue();
                return Unit.f87273a;
            default:
                m mVar3 = (m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar3;
                if (i0Var2.Z(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    y.b("Rx", TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.COLOR_PHARMA_GREEN, null, 1, 0, null, null, i0Var2, 25014, 232);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(int i2, int i3) {
        this.f47306a = i3;
    }
}
