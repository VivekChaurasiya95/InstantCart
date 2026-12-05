package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.l0;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f18710a = Pattern.compile("([a-z])=\\s?(.+)");
    public static final Pattern b = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f18711c = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    public static c0 a(String str) {
        String str2;
        b0 b0Var = new b0();
        String str3 = x.f18827h;
        if (!str.contains(str3)) {
            str3 = x.f18826g;
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String[] strArrSplit = str.split(str3, -1);
        int length = strArrSplit.length;
        int i3 = 0;
        a aVar = null;
        while (true) {
            l0 l0Var = b0Var.b;
            if (i3 >= length) {
                if (aVar != null) {
                    try {
                        l0Var.I(aVar.a());
                    } catch (IllegalArgumentException | IllegalStateException e2) {
                        throw ParserException.b(null, e2);
                    }
                }
                try {
                    if (b0Var.f18681d != null && b0Var.f18682e != null && b0Var.f18683f != null) {
                        return new c0(b0Var);
                    }
                    defpackage.e.f("One of more mandatory SDP fields are not set.");
                    return null;
                } catch (IllegalArgumentException | IllegalStateException e3) {
                    throw ParserException.b(null, e3);
                }
            }
            String str4 = strArrSplit[i3];
            if (!"".equals(str4)) {
                Matcher matcher = f18710a.matcher(str4);
                if (!matcher.matches()) {
                    String strValueOf = String.valueOf(str4);
                    throw ParserException.b(strValueOf.length() != 0 ? "Malformed SDP line: ".concat(strValueOf) : new String("Malformed SDP line: "), null);
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                switch (strGroup.hashCode()) {
                    case 97:
                        if (!strGroup.equals("a")) {
                            continue;
                        } else {
                            Matcher matcher2 = b.matcher(strGroup2);
                            if (!matcher2.matches()) {
                                String strValueOf2 = String.valueOf(str4);
                                throw ParserException.b(strValueOf2.length() != 0 ? "Malformed Attribute line: ".concat(strValueOf2) : new String("Malformed Attribute line: "), null);
                            }
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            String strGroup4 = matcher2.group(2);
                            int i4 = com.google.common.base.l.f22916a;
                            String str5 = strGroup4 != null ? strGroup4 : "";
                            if (aVar != null) {
                                aVar.f18669e.put(strGroup3, str5);
                                continue;
                            } else {
                                b0Var.f18679a.put(strGroup3, str5);
                            }
                        }
                        break;
                    case 98:
                        if (!strGroup.equals("b")) {
                            continue;
                        } else {
                            String[] strArrSplit2 = strGroup2.split(":\\s?", -1);
                            com.google.android.exoplayer2.util.c.e(strArrSplit2.length == 2);
                            int i5 = Integer.parseInt(strArrSplit2[1]);
                            if (aVar != null) {
                                aVar.f18670f = i5 * 1000;
                            } else {
                                b0Var.f18680c = i5 * 1000;
                            }
                        }
                        break;
                    case 99:
                        if (!strGroup.equals("c")) {
                            continue;
                        } else if (aVar != null) {
                            aVar.f18672h = strGroup2;
                        } else {
                            b0Var.f18685h = strGroup2;
                        }
                        break;
                    case 100:
                    case 102:
                    case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    case 110:
                    case 113:
                    case 119:
                    case 120:
                    case 121:
                    default:
                        continue;
                    case 101:
                        if (!strGroup.equals("e")) {
                            continue;
                        } else {
                            b0Var.f18688k = strGroup2;
                        }
                        break;
                    case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                        if (!strGroup.equals("i")) {
                            continue;
                        } else if (aVar != null) {
                            aVar.f18671g = strGroup2;
                        } else {
                            b0Var.f18687j = strGroup2;
                        }
                        break;
                    case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                        if (!strGroup.equals("k")) {
                            continue;
                        } else if (aVar != null) {
                            aVar.f18673i = strGroup2;
                        } else {
                            b0Var.f18686i = strGroup2;
                        }
                        break;
                    case 109:
                        if (!strGroup.equals("m")) {
                            continue;
                        } else {
                            if (aVar != null) {
                                try {
                                    l0Var.I(aVar.a());
                                } catch (IllegalArgumentException | IllegalStateException e4) {
                                    throw ParserException.b(null, e4);
                                }
                            }
                            Matcher matcher3 = f18711c.matcher(strGroup2);
                            if (!matcher3.matches()) {
                                throw ParserException.b(strGroup2.length() != 0 ? "Malformed SDP media description line: ".concat(strGroup2) : new String("Malformed SDP media description line: "), null);
                            }
                            String strGroup5 = matcher3.group(1);
                            strGroup5.getClass();
                            String strGroup6 = matcher3.group(2);
                            strGroup6.getClass();
                            String strGroup7 = matcher3.group(3);
                            strGroup7.getClass();
                            String strGroup8 = matcher3.group(4);
                            strGroup8.getClass();
                            try {
                                aVar = new a(strGroup5, Integer.parseInt(strGroup6), strGroup7, Integer.parseInt(strGroup8));
                            } catch (NumberFormatException e5) {
                                throw ParserException.b(strGroup2.length() != 0 ? "Malformed SDP media description line: ".concat(strGroup2) : new String("Malformed SDP media description line: "), e5);
                            }
                        }
                        break;
                    case 111:
                        if (!strGroup.equals("o")) {
                            continue;
                        } else {
                            b0Var.f18682e = strGroup2;
                        }
                        break;
                    case 112:
                        if (!strGroup.equals("p")) {
                            continue;
                        } else {
                            b0Var.f18689l = strGroup2;
                        }
                        break;
                    case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                        str2 = "r";
                        break;
                    case 115:
                        if (!strGroup.equals("s")) {
                            continue;
                        } else {
                            b0Var.f18681d = strGroup2;
                        }
                        break;
                    case 116:
                        if (!strGroup.equals("t")) {
                            continue;
                        } else {
                            b0Var.f18683f = strGroup2;
                        }
                        break;
                    case 117:
                        if (!strGroup.equals("u")) {
                            continue;
                        } else {
                            b0Var.f18684g = Uri.parse(strGroup2);
                        }
                        break;
                    case 118:
                        if (!strGroup.equals("v")) {
                            continue;
                        } else {
                            if (!"0".equals(strGroup2)) {
                                throw ParserException.b("SDP version " + strGroup2 + " is not supported.", null);
                            }
                        }
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 122 */:
                        str2 = "z";
                        break;
                }
                strGroup.equals(str2);
            }
            i3++;
        }
    }
}
