package in.swiggy.android.compose.instamart.giftcard.customization.data;

import in.swiggy.android.compose.screen.host.ActionBarCard;
import in.swiggy.android.compose.screen.host.CornerRadius;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.GiftCardPreviewCard;
import in.swiggy.android.compose.screen.host.GiftDimension;
import in.swiggy.android.compose.screen.host.Header;
import in.swiggy.android.compose.screen.host.InputType;
import in.swiggy.android.compose.screen.host.MessageCard;
import in.swiggy.android.compose.screen.host.MobileNumberCard;
import in.swiggy.android.compose.screen.host.MobileNumberInput;
import in.swiggy.android.compose.screen.host.PersonalMessageCard;
import in.swiggy.android.compose.screen.host.RecipientOption;
import in.swiggy.android.compose.screen.host.RecipientToggleCard;
import in.swiggy.android.compose.screen.host.RecipientType;
import in.swiggy.android.compose.screen.host.TextInput;
import in.swiggy.android.compose.screen.host.ThemeColor;
import in.swiggy.android.compose.screen.host.ThemeItemStyle;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.compose.screen.host.ThemeMessage;
import in.swiggy.android.compose.screen.host.ThemeSelectorCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.r f33231a = kotlinx.serialization.json.s.a(new in.swiggy.android.commonsui.ui.arch.b(6));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:131:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x015e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0161  */
    public static CustomizeItemWidget a(String str) {
        Object failure;
        t0 t0Var;
        ThemeItemStyle themeItemStyle;
        int iIntValue;
        String str2;
        RecipientType recipientType;
        MobileNumberInput mobileNumberInput;
        InputType inputType;
        TextInput textInput;
        if (str != null) {
            String str3 = !StringsKt.T(str) ? str : null;
            if (str3 != null) {
                try {
                    kotlin.k kVar = Result.b;
                    kotlinx.serialization.json.r rVar = f33231a;
                    rVar.getClass();
                    failure = (g) rVar.b(str3, g.Companion.serializer());
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                g gVar = (g) failure;
                if (gVar != null && (t0Var = gVar.f33204a) != null) {
                    GiftCardPreviewCard giftCardPreviewCard = new GiftCardPreviewCard("", "", "", "₹", 0L);
                    v vVar = t0Var.f33234a;
                    String str4 = vVar != null ? vVar.f33239a : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    Header header = new Header(str4);
                    List list = t0Var.b;
                    String str5 = t0Var.f33235c;
                    if (str5 == null) {
                        str5 = "";
                    }
                    y yVar = t0Var.f33236d;
                    if (yVar != null) {
                        GiftDimension giftDimensionA = m.a(yVar.f33241a);
                        GiftDimension giftDimensionA2 = m.a(yVar.b);
                        themeItemStyle = ((giftDimensionA instanceof GiftDimension.RelativeToItemWidth) || (giftDimensionA == null && giftDimensionA2 == null)) ? null : new ThemeItemStyle(giftDimensionA, giftDimensionA2);
                    } else {
                        themeItemStyle = null;
                    }
                    c cVar = t0Var.f33237e;
                    ThemeSelectorCard themeSelectorCard = new ThemeSelectorCard(header, list, str5, themeItemStyle, cVar != null ? new CornerRadius(cVar.f33195a, cVar.b, cVar.f33196c, cVar.f33197d) : null);
                    Header header2 = new Header("");
                    List list2 = gVar.b;
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            GiftCardPreviewCard giftCardPreviewCard2 = giftCardPreviewCard;
                            ThemeSelectorCard themeSelectorCard2 = themeSelectorCard;
                            RecipientToggleCard recipientToggleCard = new RecipientToggleCard(header2, arrayList);
                            MobileNumberCard mobileNumberCard = new MobileNumberCard("+91");
                            q qVar = gVar.f33205c;
                            Header header3 = new Header("");
                            if (qVar != null) {
                                int i2 = qVar.f33227a;
                                Integer numValueOf = i2 > 0 ? Integer.valueOf(i2) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 150;
                                }
                            } else {
                                iIntValue = 150;
                            }
                            MessageCard messageCard = new MessageCard(new PersonalMessageCard(header3, iIntValue, qVar != null ? qVar.f33228c : true), qVar != null ? qVar.b : false);
                            ActionBarCard actionBarCard = new ActionBarCard(EmptyList.f87280a);
                            List<n0> list3 = t0Var.f33238f;
                            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list3, 10));
                            for (n0 n0Var : list3) {
                                String str6 = n0Var.f33222a;
                                String str7 = n0Var.f33223c;
                                String str8 = str6 == null ? "" : str6;
                                String str9 = str7 == null ? "" : str7;
                                String str10 = n0Var.b;
                                if (str10 == null) {
                                    str10 = "";
                                }
                                if (StringsKt.T(str10)) {
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    str2 = str7;
                                } else {
                                    str2 = str10;
                                }
                                ThemeColor themeColor = new ThemeColor("");
                                List<q0> list4 = n0Var.f33224d;
                                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list4, 10));
                                for (q0 q0Var : list4) {
                                    String str11 = q0Var.f33229a;
                                    if (str11 == null) {
                                        str11 = "";
                                    }
                                    String str12 = q0Var.b;
                                    if (str12 == null) {
                                        str12 = "";
                                    }
                                    arrayList3.add(new ThemeMessage(str11, str12));
                                }
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj : arrayList3) {
                                    if (!StringsKt.T(((ThemeMessage) obj).f34609a)) {
                                        arrayList4.add(obj);
                                    }
                                }
                                arrayList2.add(new ThemeMap(str8, str9, str2, themeColor, arrayList4));
                            }
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj2 : arrayList2) {
                                if (!StringsKt.T(((ThemeMap) obj2).f34605a)) {
                                    arrayList5.add(obj2);
                                }
                            }
                            return new CustomizeItemWidget(giftCardPreviewCard2, themeSelectorCard2, recipientToggleCard, mobileNumberCard, messageCard, actionBarCard, arrayList5);
                        }
                        h0 h0Var = (h0) it.next();
                        String str13 = h0Var.f33208a;
                        if (str13 != null) {
                            switch (str13) {
                                case "MYSELF":
                                    recipientType = RecipientType.MYSELF;
                                    break;
                                case "SOMEONE_ELSE":
                                case "RECIPIENT_TYPE_SOMEONE_ELSE":
                                    recipientType = RecipientType.SOMEONE_ELSE;
                                    break;
                                case "RECIPIENT_TYPE_MYSELF":
                                    recipientType = RecipientType.MYSELF;
                                    break;
                                default:
                                    recipientType = RecipientType.INVALID;
                                    break;
                            }
                        } else {
                            recipientType = RecipientType.INVALID;
                        }
                        RecipientType recipientType2 = recipientType;
                        e0 e0Var = h0Var.b;
                        String str14 = e0Var != null ? e0Var.f33201a : null;
                        String str15 = str14 == null ? "" : str14;
                        boolean z = e0Var != null ? e0Var.b : false;
                        List<k0> list5 = h0Var.f33209c;
                        ArrayList arrayList6 = new ArrayList();
                        for (k0 k0Var : list5) {
                            String str16 = k0Var.f33216c;
                            if (str16 != null) {
                                switch (str16) {
                                    case "SENDER_NAME":
                                    case "INPUT_TYPE_SENDER_NAME":
                                        inputType = InputType.SENDER_NAME;
                                        break;
                                    case "RECEIVER_NAME":
                                    case "INPUT_TYPE_RECEIVER_NAME":
                                        inputType = InputType.RECEIVER_NAME;
                                        break;
                                    default:
                                        inputType = InputType.INVALID;
                                        break;
                                }
                            } else {
                                inputType = InputType.INVALID;
                            }
                            if (inputType == InputType.INVALID) {
                                textInput = null;
                            } else {
                                String str17 = k0Var.f33215a;
                                if (str17 == null) {
                                    str17 = "";
                                }
                                String str18 = k0Var.b;
                                if (str18 == null) {
                                    str18 = "";
                                }
                                textInput = new TextInput(str17, str18, inputType, k0Var.f33217d);
                            }
                            if (textInput != null) {
                                arrayList6.add(textInput);
                            }
                            giftCardPreviewCard = giftCardPreviewCard;
                            themeSelectorCard = themeSelectorCard;
                        }
                        GiftCardPreviewCard giftCardPreviewCard3 = giftCardPreviewCard;
                        ThemeSelectorCard themeSelectorCard3 = themeSelectorCard;
                        b0 b0Var = h0Var.f33210d;
                        if (b0Var == null) {
                            mobileNumberInput = null;
                        } else {
                            String str19 = b0Var.f33194a;
                            if (str19 == null) {
                                str19 = "";
                            }
                            String str20 = b0Var.b;
                            if (str20 == null) {
                                str20 = "";
                            }
                            mobileNumberInput = new MobileNumberInput(str19, str20);
                        }
                        arrayList.add(new RecipientOption(recipientType2, str15, z, arrayList6, mobileNumberInput));
                        giftCardPreviewCard = giftCardPreviewCard3;
                        themeSelectorCard = themeSelectorCard3;
                    }
                }
            }
        }
        return null;
    }
}
