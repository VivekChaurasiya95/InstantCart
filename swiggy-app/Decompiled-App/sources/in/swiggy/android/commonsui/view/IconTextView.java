package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commonsui.view.fonts.Font;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
public class IconTextView extends CommonTextView {
    public int u;

    public IconTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = 0;
        s(attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static String r(int i2) {
        String str = "e91e";
        switch (i2) {
            case 0:
                break;
            case 1:
                str = "e904";
                break;
            case 2:
                str = "e911";
                break;
            case 3:
                str = "e900";
                break;
            case 4:
                str = "e925";
                break;
            case 5:
                str = "e919";
                break;
            case 6:
                str = "e91d";
                break;
            case 7:
                str = "e922";
                break;
            case 8:
                str = "e920";
                break;
            case 9:
                str = "e921";
                break;
            case 10:
                str = "e912";
                break;
            case 11:
                str = "e902";
                break;
            case 12:
                str = "e903";
                break;
            case 13:
                str = "e951";
                break;
            case 14:
                str = "e906";
                break;
            case 15:
                str = "e907";
                break;
            case 16:
                str = "e908";
                break;
            case 17:
                str = "e909";
                break;
            case 18:
                str = "e90a";
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                str = "e90b";
                break;
            case 20:
                str = "e90c";
                break;
            case 21:
                str = "e90d";
                break;
            case 22:
                str = "e90e";
                break;
            case 23:
                str = "e91f";
                break;
            case 24:
                str = "e910";
                break;
            case 25:
                str = "e914";
                break;
            case 26:
                str = "e90f";
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                str = "e918";
                break;
            case 28:
                str = "e917";
                break;
            case 29:
                str = "e91a";
                break;
            case 30:
                str = "e924";
                break;
            case 31:
                str = "e926";
                break;
            case 32:
                str = "e905";
                break;
            case 33:
                str = "e913";
                break;
            case 34:
                str = "e915";
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                str = "e916";
                break;
            case 36:
                str = "e927";
                break;
            case 37:
                str = "e91c";
                break;
            case 38:
                str = "e923";
                break;
            case 39:
                str = "e928";
                break;
            case 40:
                str = "e929";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                str = "e91b";
                break;
            case 42:
                str = "e935";
                break;
            case 43:
                str = "e92c";
                break;
            case 44:
                str = "e92b";
                break;
            case 45:
                str = "e92d";
                break;
            case 46:
                str = "e930";
                break;
            case 47:
                str = "e931";
                break;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                str = "e933";
                break;
            case 49:
                str = "e92e";
                break;
            case 50:
                str = "e932";
                break;
            case 51:
                str = "e92f";
                break;
            case 52:
                str = "e939";
                break;
            default:
                switch (i2) {
                    case 61:
                    case 99:
                        str = "e901";
                        break;
                    case 62:
                        str = "e938";
                        break;
                    case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                        str = "e93f";
                        break;
                    case 64:
                        str = "e940";
                        break;
                    case 65:
                        str = "e93e";
                        break;
                    case 66:
                        str = "e93d";
                        break;
                    case 67:
                        str = "e93c";
                        break;
                    case 68:
                        str = "e94a";
                        break;
                    case 69:
                        str = "e949";
                        break;
                    case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                        str = "e947";
                        break;
                    case 71:
                        str = "e94b";
                        break;
                    case 72:
                        str = "e945";
                        break;
                    case 73:
                        str = "e94c";
                        break;
                    case 74:
                        str = "e94d";
                        break;
                    case 75:
                        str = "e94e";
                        break;
                    case 76:
                        str = "e94f";
                        break;
                    case 77:
                        str = "e948";
                        break;
                    case 78:
                        str = "e950";
                        break;
                    case 79:
                        str = "e953";
                        break;
                    case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                        str = "e954";
                        break;
                    case 81:
                        str = "e955";
                        break;
                    case 82:
                        str = "e968";
                        break;
                    case 83:
                        str = "e967";
                        break;
                    case 84:
                        str = "e961";
                        break;
                    case 85:
                    case 94:
                        str = "e960";
                        break;
                    case 86:
                        str = "e95d";
                        break;
                    case 87:
                        str = "e959";
                        break;
                    case 88:
                        str = "e962";
                        break;
                    case 89:
                        str = "e963";
                        break;
                    case 90:
                        str = "e966";
                        break;
                    case 91:
                        str = "e95c";
                        break;
                    case 92:
                        str = "e95b";
                        break;
                    case 93:
                        str = "e95a";
                        break;
                    case 95:
                        str = "e964";
                        break;
                    case 96:
                        str = "e965";
                        break;
                    case 97:
                        str = "e95e";
                        break;
                    case 98:
                        break;
                    case 100:
                        str = "e902";
                        break;
                    case 101:
                        str = "e903";
                        break;
                    case 102:
                        str = "e904";
                        break;
                    case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                        str = "e96a";
                        break;
                    case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                        str = "e96b";
                        break;
                    case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                        str = "e96c";
                        break;
                    case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                        str = "e943";
                        break;
                    case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                        str = "e97c";
                        break;
                    case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                        str = "e97d";
                        break;
                    case 109:
                        str = "e982";
                        break;
                    case 110:
                        str = "e983";
                        break;
                    case 111:
                        str = "e97e";
                        break;
                    case 112:
                        str = "e97f";
                        break;
                    case 113:
                        str = "e981";
                        break;
                    case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                        str = "e980";
                        break;
                    case 115:
                        str = "e984";
                        break;
                    case 116:
                        str = "e985";
                        break;
                    case 117:
                        str = "e988";
                        break;
                    case 118:
                        str = "e989";
                        break;
                    case 119:
                        str = "e987";
                        break;
                    case 120:
                        str = "e98a";
                        break;
                    case 121:
                        str = "e98c";
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 122 */:
                        str = "e98d";
                        break;
                    case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                        str = "e98e";
                        break;
                    case 124:
                        str = "e98f";
                        break;
                    case 125:
                        str = "e990";
                        break;
                    case 126:
                        str = "e98b";
                        break;
                    case 127:
                        str = "e991";
                        break;
                    case 128:
                        str = "e992";
                        break;
                    case 129:
                        str = "e993";
                        break;
                    case 130:
                        str = "e994";
                        break;
                    case 131:
                        str = "e974";
                        break;
                    case 132:
                        str = "e998";
                        break;
                    case 133:
                        str = "e997";
                        break;
                    case 134:
                        str = "e99b";
                        break;
                    case 135:
                        str = "e99c";
                        break;
                    case 136:
                        str = "e927";
                        break;
                    default:
                        str = "e912";
                        break;
                }
                break;
        }
        return new String(Character.toChars(Integer.parseInt(str, 16)));
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return in.swiggy.android.commonsui.view.fonts.d.b.e(getContext(), Font.IconFont);
    }

    public final void s(AttributeSet attributeSet) {
        setTypeface(getTypeface());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.IconTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.IconTextView_fontIcon)) {
                this.u = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.IconTextView_fontIcon, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setFontIcon(this.u);
        setIncludeFontPadding(false);
    }

    public void setFontIcon(int i2) {
        setText(r(i2));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTypeface(Typeface typeface, int i2) {
        super.setTypeface(getTypeface());
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(getTypeface());
    }

    public IconTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.u = 0;
        s(attributeSet);
    }
}
