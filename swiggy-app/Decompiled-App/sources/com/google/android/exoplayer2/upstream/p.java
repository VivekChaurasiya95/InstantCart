package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableList;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.supertooltips.ToolTip$AnimationType;
import java.util.HashMap;
import java.util.Locale;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19639a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f19640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19642e;

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public p(Context context) {
        String strG;
        int[] iArr;
        TelephonyManager telephonyManager;
        this.f19640c = context == null ? null : context.getApplicationContext();
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)) == null) {
            strG = com.google.common.base.n.g(Locale.getDefault().getCountry());
        } else {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (TextUtils.isEmpty(networkCountryIso)) {
                strG = com.google.common.base.n.g(Locale.getDefault().getCountry());
            } else {
                strG = com.google.common.base.n.g(networkCountryIso);
            }
        }
        ImmutableList immutableList = q.n;
        strG.getClass();
        byte b = -1;
        switch (strG.hashCode()) {
            case 2083:
                if (strG.equals("AD")) {
                    b = 0;
                }
                break;
            case 2084:
                if (strG.equals("AE")) {
                    b = 1;
                }
                break;
            case 2085:
                if (strG.equals("AF")) {
                    b = 2;
                }
                break;
            case 2086:
                if (strG.equals("AG")) {
                    b = 3;
                }
                break;
            case 2088:
                if (strG.equals("AI")) {
                    b = 4;
                }
                break;
            case 2091:
                if (strG.equals("AL")) {
                    b = 5;
                }
                break;
            case 2092:
                if (strG.equals("AM")) {
                    b = 6;
                }
                break;
            case 2094:
                if (strG.equals("AO")) {
                    b = 7;
                }
                break;
            case 2096:
                if (strG.equals("AQ")) {
                    b = 8;
                }
                break;
            case 2097:
                if (strG.equals("AR")) {
                    b = 9;
                }
                break;
            case 2098:
                if (strG.equals("AS")) {
                    b = 10;
                }
                break;
            case 2099:
                if (strG.equals("AT")) {
                    b = 11;
                }
                break;
            case 2100:
                if (strG.equals("AU")) {
                    b = 12;
                }
                break;
            case 2102:
                if (strG.equals("AW")) {
                    b = 13;
                }
                break;
            case 2103:
                if (strG.equals("AX")) {
                    b = 14;
                }
                break;
            case 2105:
                if (strG.equals("AZ")) {
                    b = 15;
                }
                break;
            case 2111:
                if (strG.equals("BA")) {
                    b = 16;
                }
                break;
            case 2112:
                if (strG.equals("BB")) {
                    b = 17;
                }
                break;
            case 2114:
                if (strG.equals("BD")) {
                    b = 18;
                }
                break;
            case 2115:
                if (strG.equals("BE")) {
                    b = 19;
                }
                break;
            case 2116:
                if (strG.equals("BF")) {
                    b = 20;
                }
                break;
            case 2117:
                if (strG.equals("BG")) {
                    b = 21;
                }
                break;
            case 2118:
                if (strG.equals("BH")) {
                    b = 22;
                }
                break;
            case 2119:
                if (strG.equals("BI")) {
                    b = 23;
                }
                break;
            case 2120:
                if (strG.equals("BJ")) {
                    b = 24;
                }
                break;
            case 2122:
                if (strG.equals("BL")) {
                    b = 25;
                }
                break;
            case 2123:
                if (strG.equals("BM")) {
                    b = 26;
                }
                break;
            case 2124:
                if (strG.equals("BN")) {
                    b = 27;
                }
                break;
            case 2125:
                if (strG.equals("BO")) {
                    b = 28;
                }
                break;
            case 2127:
                if (strG.equals("BQ")) {
                    b = 29;
                }
                break;
            case 2128:
                if (strG.equals("BR")) {
                    b = 30;
                }
                break;
            case 2129:
                if (strG.equals("BS")) {
                    b = 31;
                }
                break;
            case 2130:
                if (strG.equals("BT")) {
                    b = 32;
                }
                break;
            case 2133:
                if (strG.equals("BW")) {
                    b = 33;
                }
                break;
            case 2135:
                if (strG.equals("BY")) {
                    b = 34;
                }
                break;
            case 2136:
                if (strG.equals("BZ")) {
                    b = 35;
                }
                break;
            case 2142:
                if (strG.equals("CA")) {
                    b = 36;
                }
                break;
            case 2145:
                if (strG.equals("CD")) {
                    b = 37;
                }
                break;
            case 2147:
                if (strG.equals("CF")) {
                    b = 38;
                }
                break;
            case 2148:
                if (strG.equals("CG")) {
                    b = 39;
                }
                break;
            case 2149:
                if (strG.equals("CH")) {
                    b = 40;
                }
                break;
            case 2150:
                if (strG.equals("CI")) {
                    b = 41;
                }
                break;
            case 2152:
                if (strG.equals("CK")) {
                    b = 42;
                }
                break;
            case 2153:
                if (strG.equals("CL")) {
                    b = 43;
                }
                break;
            case 2154:
                if (strG.equals("CM")) {
                    b = 44;
                }
                break;
            case 2155:
                if (strG.equals("CN")) {
                    b = 45;
                }
                break;
            case 2156:
                if (strG.equals("CO")) {
                    b = 46;
                }
                break;
            case 2159:
                if (strG.equals("CR")) {
                    b = 47;
                }
                break;
            case 2162:
                if (strG.equals("CU")) {
                    b = 48;
                }
                break;
            case 2163:
                if (strG.equals("CV")) {
                    b = 49;
                }
                break;
            case 2164:
                if (strG.equals("CW")) {
                    b = 50;
                }
                break;
            case 2165:
                if (strG.equals("CX")) {
                    b = 51;
                }
                break;
            case 2166:
                if (strG.equals("CY")) {
                    b = 52;
                }
                break;
            case 2167:
                if (strG.equals("CZ")) {
                    b = 53;
                }
                break;
            case 2177:
                if (strG.equals("DE")) {
                    b = 54;
                }
                break;
            case 2182:
                if (strG.equals("DJ")) {
                    b = 55;
                }
                break;
            case 2183:
                if (strG.equals("DK")) {
                    b = 56;
                }
                break;
            case 2185:
                if (strG.equals("DM")) {
                    b = 57;
                }
                break;
            case 2187:
                if (strG.equals("DO")) {
                    b = 58;
                }
                break;
            case 2198:
                if (strG.equals("DZ")) {
                    b = 59;
                }
                break;
            case 2206:
                if (strG.equals("EC")) {
                    b = 60;
                }
                break;
            case 2208:
                if (strG.equals("EE")) {
                    b = 61;
                }
                break;
            case 2210:
                if (strG.equals("EG")) {
                    b = 62;
                }
                break;
            case 2221:
                if (strG.equals("ER")) {
                    b = 63;
                }
                break;
            case 2222:
                if (strG.equals("ES")) {
                    b = 64;
                }
                break;
            case 2223:
                if (strG.equals("ET")) {
                    b = 65;
                }
                break;
            case 2243:
                if (strG.equals("FI")) {
                    b = 66;
                }
                break;
            case 2244:
                if (strG.equals("FJ")) {
                    b = 67;
                }
                break;
            case 2245:
                if (strG.equals("FK")) {
                    b = 68;
                }
                break;
            case 2247:
                if (strG.equals("FM")) {
                    b = 69;
                }
                break;
            case 2249:
                if (strG.equals("FO")) {
                    b = 70;
                }
                break;
            case 2252:
                if (strG.equals("FR")) {
                    b = 71;
                }
                break;
            case 2266:
                if (strG.equals("GA")) {
                    b = 72;
                }
                break;
            case 2267:
                if (strG.equals("GB")) {
                    b = 73;
                }
                break;
            case 2269:
                if (strG.equals("GD")) {
                    b = 74;
                }
                break;
            case 2270:
                if (strG.equals("GE")) {
                    b = 75;
                }
                break;
            case 2271:
                if (strG.equals("GF")) {
                    b = 76;
                }
                break;
            case 2272:
                if (strG.equals("GG")) {
                    b = 77;
                }
                break;
            case 2273:
                if (strG.equals("GH")) {
                    b = 78;
                }
                break;
            case 2274:
                if (strG.equals("GI")) {
                    b = 79;
                }
                break;
            case 2277:
                if (strG.equals("GL")) {
                    b = 80;
                }
                break;
            case 2278:
                if (strG.equals("GM")) {
                    b = 81;
                }
                break;
            case 2279:
                if (strG.equals("GN")) {
                    b = 82;
                }
                break;
            case 2281:
                if (strG.equals("GP")) {
                    b = 83;
                }
                break;
            case 2282:
                if (strG.equals("GQ")) {
                    b = 84;
                }
                break;
            case 2283:
                if (strG.equals("GR")) {
                    b = 85;
                }
                break;
            case 2285:
                if (strG.equals("GT")) {
                    b = 86;
                }
                break;
            case 2286:
                if (strG.equals("GU")) {
                    b = 87;
                }
                break;
            case 2288:
                if (strG.equals("GW")) {
                    b = 88;
                }
                break;
            case 2290:
                if (strG.equals("GY")) {
                    b = 89;
                }
                break;
            case 2307:
                if (strG.equals("HK")) {
                    b = 90;
                }
                break;
            case 2310:
                if (strG.equals("HN")) {
                    b = 91;
                }
                break;
            case 2314:
                if (strG.equals("HR")) {
                    b = 92;
                }
                break;
            case 2316:
                if (strG.equals("HT")) {
                    b = 93;
                }
                break;
            case 2317:
                if (strG.equals("HU")) {
                    b = 94;
                }
                break;
            case 2331:
                if (strG.equals("ID")) {
                    b = 95;
                }
                break;
            case 2332:
                if (strG.equals("IE")) {
                    b = 96;
                }
                break;
            case 2339:
                if (strG.equals("IL")) {
                    b = 97;
                }
                break;
            case 2340:
                if (strG.equals("IM")) {
                    b = 98;
                }
                break;
            case 2341:
                if (strG.equals(RegionUtil.SubRegionUtil.SUB_REGION_STRING_IN)) {
                    b = 99;
                }
                break;
            case 2342:
                if (strG.equals("IO")) {
                    b = 100;
                }
                break;
            case 2344:
                if (strG.equals("IQ")) {
                    b = 101;
                }
                break;
            case 2345:
                if (strG.equals("IR")) {
                    b = 102;
                }
                break;
            case 2346:
                if (strG.equals("IS")) {
                    b = 103;
                }
                break;
            case 2347:
                if (strG.equals("IT")) {
                    b = 104;
                }
                break;
            case 2363:
                if (strG.equals("JE")) {
                    b = 105;
                }
                break;
            case 2371:
                if (strG.equals("JM")) {
                    b = 106;
                }
                break;
            case 2373:
                if (strG.equals("JO")) {
                    b = 107;
                }
                break;
            case 2374:
                if (strG.equals("JP")) {
                    b = 108;
                }
                break;
            case 2394:
                if (strG.equals("KE")) {
                    b = 109;
                }
                break;
            case 2396:
                if (strG.equals("KG")) {
                    b = 110;
                }
                break;
            case 2397:
                if (strG.equals("KH")) {
                    b = 111;
                }
                break;
            case 2398:
                if (strG.equals("KI")) {
                    b = 112;
                }
                break;
            case 2402:
                if (strG.equals("KM")) {
                    b = 113;
                }
                break;
            case 2405:
                if (strG.equals("KP")) {
                    b = 114;
                }
                break;
            case 2407:
                if (strG.equals("KR")) {
                    b = 115;
                }
                break;
            case 2412:
                if (strG.equals("KW")) {
                    b = 116;
                }
                break;
            case 2414:
                if (strG.equals("KY")) {
                    b = 117;
                }
                break;
            case 2415:
                if (strG.equals("KZ")) {
                    b = 118;
                }
                break;
            case 2421:
                if (strG.equals("LA")) {
                    b = 119;
                }
                break;
            case 2422:
                if (strG.equals("LB")) {
                    b = 120;
                }
                break;
            case 2423:
                if (strG.equals("LC")) {
                    b = 121;
                }
                break;
            case 2429:
                if (strG.equals("LI")) {
                    b = 122;
                }
                break;
            case 2431:
                if (strG.equals("LK")) {
                    b = 123;
                }
                break;
            case 2438:
                if (strG.equals("LR")) {
                    b = 124;
                }
                break;
            case 2439:
                if (strG.equals("LS")) {
                    b = 125;
                }
                break;
            case 2440:
                if (strG.equals("LT")) {
                    b = 126;
                }
                break;
            case 2441:
                if (strG.equals("LU")) {
                    b = 127;
                }
                break;
            case 2442:
                if (strG.equals("LV")) {
                    b = 128;
                }
                break;
            case 2445:
                if (strG.equals("LY")) {
                    b = 129;
                }
                break;
            case 2452:
                if (strG.equals("MA")) {
                    b = 130;
                }
                break;
            case 2454:
                if (strG.equals("MC")) {
                    b = 131;
                }
                break;
            case 2455:
                if (strG.equals("MD")) {
                    b = 132;
                }
                break;
            case 2456:
                if (strG.equals("ME")) {
                    b = 133;
                }
                break;
            case 2457:
                if (strG.equals("MF")) {
                    b = 134;
                }
                break;
            case 2458:
                if (strG.equals("MG")) {
                    b = 135;
                }
                break;
            case 2459:
                if (strG.equals("MH")) {
                    b = 136;
                }
                break;
            case 2462:
                if (strG.equals("MK")) {
                    b = 137;
                }
                break;
            case 2463:
                if (strG.equals("ML")) {
                    b = 138;
                }
                break;
            case 2464:
                if (strG.equals("MM")) {
                    b = 139;
                }
                break;
            case 2465:
                if (strG.equals("MN")) {
                    b = 140;
                }
                break;
            case 2466:
                if (strG.equals("MO")) {
                    b = 141;
                }
                break;
            case 2467:
                if (strG.equals("MP")) {
                    b = 142;
                }
                break;
            case 2468:
                if (strG.equals("MQ")) {
                    b = 143;
                }
                break;
            case 2469:
                if (strG.equals("MR")) {
                    b = 144;
                }
                break;
            case 2470:
                if (strG.equals("MS")) {
                    b = 145;
                }
                break;
            case 2471:
                if (strG.equals("MT")) {
                    b = 146;
                }
                break;
            case 2472:
                if (strG.equals("MU")) {
                    b = 147;
                }
                break;
            case 2473:
                if (strG.equals("MV")) {
                    b = 148;
                }
                break;
            case 2474:
                if (strG.equals("MW")) {
                    b = 149;
                }
                break;
            case 2475:
                if (strG.equals("MX")) {
                    b = 150;
                }
                break;
            case 2476:
                if (strG.equals("MY")) {
                    b = 151;
                }
                break;
            case 2477:
                if (strG.equals("MZ")) {
                    b = 152;
                }
                break;
            case 2483:
                if (strG.equals(RegionUtil.REGION_STRING_NA)) {
                    b = 153;
                }
                break;
            case 2485:
                if (strG.equals("NC")) {
                    b = 154;
                }
                break;
            case 2487:
                if (strG.equals("NE")) {
                    b = 155;
                }
                break;
            case 2489:
                if (strG.equals("NG")) {
                    b = 156;
                }
                break;
            case 2491:
                if (strG.equals("NI")) {
                    b = 157;
                }
                break;
            case 2494:
                if (strG.equals("NL")) {
                    b = 158;
                }
                break;
            case 2497:
                if (strG.equals(Agent.MONO_INSTRUMENTATION_FLAG)) {
                    b = 159;
                }
                break;
            case 2498:
                if (strG.equals("NP")) {
                    b = 160;
                }
                break;
            case 2500:
                if (strG.equals("NR")) {
                    b = 161;
                }
                break;
            case 2503:
                if (strG.equals("NU")) {
                    b = 162;
                }
                break;
            case 2508:
                if (strG.equals("NZ")) {
                    b = 163;
                }
                break;
            case 2526:
                if (strG.equals("OM")) {
                    b = 164;
                }
                break;
            case 2545:
                if (strG.equals("PA")) {
                    b = 165;
                }
                break;
            case 2549:
                if (strG.equals("PE")) {
                    b = 166;
                }
                break;
            case 2550:
                if (strG.equals("PF")) {
                    b = 167;
                }
                break;
            case 2551:
                if (strG.equals("PG")) {
                    b = 168;
                }
                break;
            case 2552:
                if (strG.equals("PH")) {
                    b = 169;
                }
                break;
            case 2555:
                if (strG.equals("PK")) {
                    b = 170;
                }
                break;
            case 2556:
                if (strG.equals("PL")) {
                    b = 171;
                }
                break;
            case 2557:
                if (strG.equals("PM")) {
                    b = 172;
                }
                break;
            case 2562:
                if (strG.equals("PR")) {
                    b = 173;
                }
                break;
            case 2563:
                if (strG.equals("PS")) {
                    b = 174;
                }
                break;
            case 2564:
                if (strG.equals("PT")) {
                    b = 175;
                }
                break;
            case 2567:
                if (strG.equals("PW")) {
                    b = 176;
                }
                break;
            case 2569:
                if (strG.equals("PY")) {
                    b = 177;
                }
                break;
            case 2576:
                if (strG.equals("QA")) {
                    b = 178;
                }
                break;
            case 2611:
                if (strG.equals("RE")) {
                    b = 179;
                }
                break;
            case 2621:
                if (strG.equals("RO")) {
                    b = 180;
                }
                break;
            case 2625:
                if (strG.equals("RS")) {
                    b = 181;
                }
                break;
            case 2627:
                if (strG.equals("RU")) {
                    b = 182;
                }
                break;
            case 2629:
                if (strG.equals("RW")) {
                    b = 183;
                }
                break;
            case 2638:
                if (strG.equals("SA")) {
                    b = 184;
                }
                break;
            case 2639:
                if (strG.equals("SB")) {
                    b = 185;
                }
                break;
            case 2640:
                if (strG.equals("SC")) {
                    b = 186;
                }
                break;
            case 2641:
                if (strG.equals("SD")) {
                    b = 187;
                }
                break;
            case 2642:
                if (strG.equals("SE")) {
                    b = PSSSigner.TRAILER_IMPLICIT;
                }
                break;
            case 2644:
                if (strG.equals("SG")) {
                    b = 189;
                }
                break;
            case 2645:
                if (strG.equals("SH")) {
                    b = 190;
                }
                break;
            case 2646:
                if (strG.equals("SI")) {
                    b = 191;
                }
                break;
            case 2647:
                if (strG.equals("SJ")) {
                    b = 192;
                }
                break;
            case 2648:
                if (strG.equals("SK")) {
                    b = 193;
                }
                break;
            case 2649:
                if (strG.equals("SL")) {
                    b = 194;
                }
                break;
            case 2650:
                if (strG.equals("SM")) {
                    b = 195;
                }
                break;
            case 2651:
                if (strG.equals("SN")) {
                    b = 196;
                }
                break;
            case 2652:
                if (strG.equals("SO")) {
                    b = 197;
                }
                break;
            case 2655:
                if (strG.equals("SR")) {
                    b = 198;
                }
                break;
            case 2656:
                if (strG.equals("SS")) {
                    b = 199;
                }
                break;
            case 2657:
                if (strG.equals("ST")) {
                    b = 200;
                }
                break;
            case 2659:
                if (strG.equals("SV")) {
                    b = 201;
                }
                break;
            case 2661:
                if (strG.equals("SX")) {
                    b = 202;
                }
                break;
            case 2662:
                if (strG.equals("SY")) {
                    b = 203;
                }
                break;
            case 2663:
                if (strG.equals("SZ")) {
                    b = 204;
                }
                break;
            case 2671:
                if (strG.equals("TC")) {
                    b = 205;
                }
                break;
            case 2672:
                if (strG.equals("TD")) {
                    b = 206;
                }
                break;
            case 2675:
                if (strG.equals("TG")) {
                    b = 207;
                }
                break;
            case 2676:
                if (strG.equals("TH")) {
                    b = 208;
                }
                break;
            case 2678:
                if (strG.equals("TJ")) {
                    b = 209;
                }
                break;
            case 2680:
                if (strG.equals("TL")) {
                    b = 210;
                }
                break;
            case 2681:
                if (strG.equals("TM")) {
                    b = 211;
                }
                break;
            case 2682:
                if (strG.equals("TN")) {
                    b = 212;
                }
                break;
            case 2683:
                if (strG.equals("TO")) {
                    b = 213;
                }
                break;
            case 2686:
                if (strG.equals("TR")) {
                    b = 214;
                }
                break;
            case 2688:
                if (strG.equals("TT")) {
                    b = 215;
                }
                break;
            case 2690:
                if (strG.equals("TV")) {
                    b = 216;
                }
                break;
            case 2691:
                if (strG.equals("TW")) {
                    b = 217;
                }
                break;
            case 2694:
                if (strG.equals("TZ")) {
                    b = 218;
                }
                break;
            case 2700:
                if (strG.equals("UA")) {
                    b = 219;
                }
                break;
            case 2706:
                if (strG.equals("UG")) {
                    b = 220;
                }
                break;
            case 2718:
                if (strG.equals("US")) {
                    b = 221;
                }
                break;
            case 2724:
                if (strG.equals("UY")) {
                    b = 222;
                }
                break;
            case 2725:
                if (strG.equals("UZ")) {
                    b = 223;
                }
                break;
            case 2733:
                if (strG.equals("VC")) {
                    b = 224;
                }
                break;
            case 2735:
                if (strG.equals("VE")) {
                    b = 225;
                }
                break;
            case 2737:
                if (strG.equals("VG")) {
                    b = 226;
                }
                break;
            case 2739:
                if (strG.equals("VI")) {
                    b = 227;
                }
                break;
            case 2744:
                if (strG.equals("VN")) {
                    b = 228;
                }
                break;
            case 2751:
                if (strG.equals("VU")) {
                    b = 229;
                }
                break;
            case 2767:
                if (strG.equals("WF")) {
                    b = 230;
                }
                break;
            case 2780:
                if (strG.equals("WS")) {
                    b = 231;
                }
                break;
            case 2803:
                if (strG.equals("XK")) {
                    b = 232;
                }
                break;
            case 2828:
                if (strG.equals("YE")) {
                    b = 233;
                }
                break;
            case 2843:
                if (strG.equals("YT")) {
                    b = 234;
                }
                break;
            case 2855:
                if (strG.equals("ZA")) {
                    b = 235;
                }
                break;
            case 2867:
                if (strG.equals("ZM")) {
                    b = 236;
                }
                break;
            case 2877:
                if (strG.equals("ZW")) {
                    b = 237;
                }
                break;
        }
        switch (b) {
            case 0:
            case 26:
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
            case 121:
                iArr = new int[]{1, 2, 0, 0, 2, 2};
                break;
            case 1:
                iArr = new int[]{1, 4, 4, 4, 3, 2};
                break;
            case 2:
            case 93:
            case 155:
            case 187:
            case 196:
            case MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR /* 206 */:
            case 225:
            case 233:
                iArr = new int[]{4, 4, 4, 4, 2, 2};
                break;
            case 3:
                iArr = new int[]{2, 3, 1, 2, 2, 2};
                break;
            case 4:
            case 25:
            case 51:
            case 57:
            case 74:
            case 145:
            case 224:
                iArr = new int[]{1, 2, 2, 2, 2, 2};
                break;
            case 5:
            case 16:
            case 117:
                iArr = new int[]{1, 2, 0, 1, 2, 2};
                break;
            case 6:
                iArr = new int[]{2, 3, 2, 4, 2, 2};
                break;
            case 7:
            case 44:
                iArr = new int[]{3, 4, 3, 2, 2, 2};
                break;
            case 8:
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
            case 100:
            case 162:
            case 190:
            case 199:
            case 216:
                iArr = new int[]{4, 2, 2, 2, 2, 2};
                break;
            case 9:
                iArr = new int[]{2, 4, 1, 1, 2, 2};
                break;
            case 10:
                iArr = new int[]{2, 2, 2, 3, 2, 2};
                break;
            case 11:
            case 40:
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
            case 188:
            case 193:
                iArr = new int[]{0, 0, 0, 0, 0, 2};
                break;
            case 12:
                iArr = new int[]{0, 1, 0, 1, 2, 2};
                break;
            case 13:
            case 87:
                iArr = new int[]{1, 2, 4, 4, 2, 2};
                break;
            case 14:
            case 79:
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
            case 142:
            case 172:
            case 192:
            case 195:
                iArr = new int[]{0, 2, 2, 2, 2, 2};
                break;
            case 15:
            case 154:
                iArr = new int[]{3, 2, 4, 4, 2, 2};
                break;
            case 17:
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
            case 77:
                iArr = new int[]{0, 2, 0, 0, 2, 2};
                break;
            case 18:
            case 151:
                iArr = new int[]{2, 1, 3, 3, 2, 2};
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                iArr = new int[]{0, 0, 3, 3, 2, 2};
                break;
            case 20:
                iArr = new int[]{4, 3, 4, 3, 2, 2};
                break;
            case 21:
            case 53:
            case 191:
                iArr = new int[]{0, 0, 0, 0, 1, 2};
                break;
            case 22:
                iArr = new int[]{1, 2, 2, 4, 4, 2};
                break;
            case 23:
            case 59:
            case MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE /* 203 */:
            case 210:
                iArr = new int[]{4, 3, 4, 4, 2, 2};
                break;
            case 24:
                iArr = new int[]{4, 4, 3, 4, 2, 2};
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                iArr = new int[]{3, 2, 1, 1, 2, 2};
                break;
            case 28:
                iArr = new int[]{1, 3, 3, 2, 2, 2};
                break;
            case 29:
                iArr = new int[]{1, 2, 2, 0, 2, 2};
                break;
            case 30:
            case 198:
                iArr = new int[]{2, 3, 2, 2, 2, 2};
                break;
            case 31:
                iArr = new int[]{4, 2, 2, 3, 2, 2};
                break;
            case 32:
                iArr = new int[]{3, 1, 3, 2, 2, 2};
                break;
            case 33:
            case 89:
                iArr = new int[]{3, 4, 1, 0, 2, 2};
                break;
            case 34:
                iArr = new int[]{0, 1, 1, 3, 2, 2};
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                iArr = new int[]{2, 4, 2, 2, 2, 2};
                break;
            case 36:
                iArr = new int[]{0, 2, 1, 2, 4, 1};
                break;
            case 37:
                iArr = new int[]{4, 2, 3, 1, 2, 2};
                break;
            case 38:
                iArr = new int[]{4, 2, 3, 2, 2, 2};
                break;
            case 39:
            case 150:
                iArr = new int[]{2, 4, 3, 4, 2, 2};
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                iArr = new int[]{3, 3, 3, 4, 2, 2};
                break;
            case 42:
                iArr = new int[]{2, 2, 2, 1, 2, 2};
                break;
            case 43:
            case 171:
            case 221:
                iArr = new int[]{1, 1, 2, 2, 3, 2};
                break;
            case 45:
                iArr = new int[]{2, 0, 2, 2, 3, 1};
                break;
            case 46:
                iArr = new int[]{2, 2, 4, 2, 2, 2};
                break;
            case 47:
                iArr = new int[]{2, 2, 4, 4, 2, 2};
                break;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
            case 168:
                iArr = new int[]{4, 4, 3, 2, 2, 2};
                break;
            case 49:
                iArr = new int[]{2, 3, 1, 0, 2, 2};
                break;
            case 50:
                iArr = new int[]{2, 2, 0, 0, 2, 2};
                break;
            case 52:
                iArr = new int[]{1, 0, 0, 0, 1, 2};
                break;
            case 54:
                iArr = new int[]{0, 0, 2, 2, 1, 2};
                break;
            case 55:
                iArr = new int[]{4, 1, 4, 4, 2, 2};
                break;
            case 56:
                iArr = new int[]{0, 0, 1, 0, 0, 2};
                break;
            case 58:
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                iArr = new int[]{3, 4, 4, 4, 2, 2};
                break;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                iArr = new int[]{2, 4, 2, 1, 2, 2};
                break;
            case 61:
            case 126:
            case 128:
            case 146:
                iArr = new int[]{0, 0, 0, 0, 2, 2};
                break;
            case 62:
                iArr = new int[]{3, 4, 2, 3, 2, 2};
                break;
            case 64:
            case 96:
                iArr = new int[]{0, 1, 1, 1, 2, 2};
                break;
            case 65:
                iArr = new int[]{4, 4, 3, 1, 2, 2};
                break;
            case 66:
                iArr = new int[]{0, 0, 0, 1, 0, 2};
                break;
            case 67:
                iArr = new int[]{3, 1, 3, 3, 2, 2};
                break;
            case 68:
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
            case 130:
            case 152:
            case 200:
                iArr = new int[]{3, 2, 2, 2, 2, 2};
                break;
            case 69:
                iArr = new int[]{3, 2, 4, 2, 2, 2};
                break;
            case 71:
                iArr = new int[]{1, 1, 2, 1, 1, 1};
                break;
            case 72:
                iArr = new int[]{2, 3, 1, 1, 2, 2};
                break;
            case 73:
                iArr = new int[]{0, 0, 1, 1, 2, 3};
                break;
            case 75:
                iArr = new int[]{1, 1, 1, 3, 2, 2};
                break;
            case 76:
            case 83:
            case 143:
                iArr = new int[]{2, 1, 2, 3, 2, 2};
                break;
            case 78:
                iArr = new int[]{3, 2, 3, 2, 2, 2};
                break;
            case 81:
            case 230:
                iArr = new int[]{4, 2, 2, 4, 2, 2};
                break;
            case 82:
                iArr = new int[]{4, 3, 4, 2, 2, 2};
                break;
            case 84:
                iArr = new int[]{4, 2, 3, 4, 2, 2};
                break;
            case 85:
            case 92:
            case 132:
            case 137:
            case 181:
                iArr = new int[]{1, 0, 0, 0, 2, 2};
                break;
            case 86:
                iArr = new int[]{2, 3, 2, 1, 2, 2};
                break;
            case 88:
            case 218:
                iArr = new int[]{3, 4, 3, 3, 2, 2};
                break;
            case 90:
                iArr = new int[]{0, 1, 2, 3, 2, 0};
                break;
            case 91:
            case 170:
            case 197:
                iArr = new int[]{3, 2, 3, 3, 2, 2};
                break;
            case 94:
                iArr = new int[]{0, 0, 0, 1, 3, 2};
                break;
            case 95:
                iArr = new int[]{3, 2, 3, 3, 3, 2};
                break;
            case 97:
                iArr = new int[]{1, 1, 2, 3, 4, 2};
                break;
            case 98:
                iArr = new int[]{0, 2, 0, 1, 2, 2};
                break;
            case 99:
                iArr = new int[]{1, 1, 3, 2, 4, 3};
                break;
            case 101:
            case 220:
                iArr = new int[]{3, 3, 3, 3, 2, 2};
                break;
            case 102:
                iArr = new int[]{3, 0, 1, 1, 3, 0};
                break;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                iArr = new int[]{0, 1, 0, 1, 1, 2};
                break;
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                iArr = new int[]{3, 2, 1, 2, 2, 2};
                break;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
            case 133:
                iArr = new int[]{1, 0, 0, 1, 2, 2};
                break;
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                iArr = new int[]{0, 1, 0, 1, 1, 1};
                break;
            case 109:
                iArr = new int[]{3, 3, 2, 2, 2, 2};
                break;
            case 110:
                iArr = new int[]{2, 1, 1, 1, 2, 2};
                break;
            case 111:
                iArr = new int[]{1, 1, 4, 2, 2, 2};
                break;
            case 112:
            case 113:
            case 129:
            case 185:
                iArr = new int[]{4, 2, 4, 3, 2, 2};
                break;
            case 115:
                iArr = new int[]{0, 0, 1, 3, 4, 4};
                break;
            case 116:
                iArr = new int[]{1, 1, 0, 0, 0, 2};
                break;
            case 118:
                iArr = new int[]{1, 1, 2, 2, 2, 2};
                break;
            case 119:
            case 222:
                iArr = new int[]{2, 2, 1, 2, 2, 2};
                break;
            case 120:
                iArr = new int[]{3, 2, 1, 4, 2, 2};
                break;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                iArr = new int[]{3, 1, 3, 4, 4, 2};
                break;
            case 124:
                iArr = new int[]{3, 4, 4, 3, 2, 2};
                break;
            case 125:
                iArr = new int[]{3, 3, 4, 3, 2, 2};
                break;
            case 127:
                iArr = new int[]{1, 0, 2, 2, 2, 2};
                break;
            case 131:
                iArr = new int[]{0, 2, 2, 0, 2, 2};
                break;
            case 134:
                iArr = new int[]{1, 2, 1, 0, 2, 2};
                break;
            case 135:
                iArr = new int[]{3, 4, 2, 2, 2, 2};
                break;
            case 136:
                iArr = new int[]{3, 2, 2, 4, 2, 2};
                break;
            case 138:
                iArr = new int[]{4, 3, 3, 1, 2, 2};
                break;
            case 139:
                iArr = new int[]{2, 4, 3, 3, 2, 2};
                break;
            case 140:
                iArr = new int[]{2, 0, 1, 2, 2, 2};
                break;
            case 141:
                iArr = new int[]{0, 2, 4, 4, 2, 2};
                break;
            case 144:
                iArr = new int[]{4, 1, 3, 4, 2, 2};
                break;
            case 147:
                iArr = new int[]{3, 1, 1, 2, 2, 2};
                break;
            case 148:
                iArr = new int[]{3, 4, 1, 4, 2, 2};
                break;
            case 149:
                iArr = new int[]{4, 2, 1, 0, 2, 2};
                break;
            case 153:
                iArr = new int[]{4, 3, 2, 2, 2, 2};
                break;
            case 156:
                iArr = new int[]{3, 4, 1, 1, 2, 2};
                break;
            case 157:
                iArr = new int[]{2, 3, 4, 3, 2, 2};
                break;
            case 158:
                iArr = new int[]{0, 0, 3, 2, 0, 4};
                break;
            case 159:
                iArr = new int[]{0, 0, 2, 0, 0, 2};
                break;
            case 160:
                iArr = new int[]{2, 1, 4, 3, 2, 2};
                break;
            case 161:
                iArr = new int[]{3, 2, 2, 0, 2, 2};
                break;
            case 163:
                iArr = new int[]{1, 0, 1, 2, 4, 2};
                break;
            case 164:
                iArr = new int[]{2, 3, 1, 3, 4, 2};
                break;
            case 165:
                iArr = new int[]{1, 3, 3, 3, 2, 2};
                break;
            case 166:
                iArr = new int[]{2, 3, 4, 4, 4, 2};
                break;
            case 167:
                iArr = new int[]{2, 3, 3, 1, 2, 2};
                break;
            case 169:
                iArr = new int[]{2, 2, 3, 3, 3, 2};
                break;
            case 173:
                iArr = new int[]{2, 3, 2, 2, 3, 3};
                break;
            case 174:
                iArr = new int[]{3, 4, 1, 2, 2, 2};
                break;
            case 175:
                iArr = new int[]{0, 1, 0, 0, 2, 2};
                break;
            case 176:
                iArr = new int[]{2, 2, 4, 1, 2, 2};
                break;
            case 177:
                iArr = new int[]{2, 2, 3, 2, 2, 2};
                break;
            case 178:
                iArr = new int[]{2, 4, 2, 4, 4, 2};
                break;
            case 179:
                iArr = new int[]{1, 1, 1, 2, 2, 2};
                break;
            case 180:
                iArr = new int[]{0, 0, 1, 1, 1, 2};
                break;
            case 182:
                iArr = new int[]{0, 0, 0, 1, 2, 2};
                break;
            case 183:
                iArr = new int[]{3, 4, 3, 0, 2, 2};
                break;
            case 184:
            case 212:
            case 226:
                iArr = new int[]{2, 2, 1, 1, 2, 2};
                break;
            case 186:
                iArr = new int[]{4, 3, 0, 2, 2, 2};
                break;
            case 189:
                iArr = new int[]{1, 1, 2, 3, 1, 4};
                break;
            case 194:
                iArr = new int[]{4, 3, 4, 1, 2, 2};
                break;
            case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                iArr = new int[]{2, 2, 3, 3, 2, 2};
                break;
            case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                iArr = new int[]{2, 2, 1, 0, 2, 2};
                break;
            case MlKitException.CODE_SCANNER_TASK_IN_PROGRESS /* 204 */:
                iArr = new int[]{4, 3, 2, 4, 2, 2};
                break;
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                iArr = new int[]{3, 3, 2, 0, 2, 2};
                break;
            case 208:
                iArr = new int[]{0, 3, 2, 3, 3, 0};
                break;
            case 209:
                iArr = new int[]{4, 2, 4, 4, 2, 2};
                break;
            case 211:
                iArr = new int[]{4, 2, 4, 2, 2, 2};
                break;
            case 213:
                iArr = new int[]{4, 2, 3, 3, 2, 2};
                break;
            case 214:
                iArr = new int[]{1, 1, 0, 1, 2, 2};
                break;
            case 215:
                iArr = new int[]{1, 4, 1, 1, 2, 2};
                break;
            case 217:
                iArr = new int[]{0, 0, 0, 0, 0, 0};
                break;
            case 219:
                iArr = new int[]{0, 3, 1, 1, 2, 2};
                break;
            case 223:
                iArr = new int[]{2, 2, 3, 4, 2, 2};
                break;
            case 227:
                iArr = new int[]{1, 2, 1, 3, 2, 2};
                break;
            case 228:
                iArr = new int[]{0, 3, 3, 4, 2, 2};
                break;
            case 229:
                iArr = new int[]{4, 2, 2, 1, 2, 2};
                break;
            case 231:
                iArr = new int[]{3, 1, 2, 1, 2, 2};
                break;
            case 232:
                iArr = new int[]{1, 1, 1, 1, 2, 2};
                break;
            case 234:
                iArr = new int[]{4, 1, 1, 1, 2, 2};
                break;
            case 235:
                iArr = new int[]{3, 3, 1, 1, 1, 2};
                break;
            case 236:
                iArr = new int[]{3, 3, 4, 2, 2, 2};
                break;
            case 237:
                iArr = new int[]{3, 2, 4, 3, 2, 2};
                break;
            default:
                iArr = new int[]{2, 2, 2, 2, 2, 2};
                break;
        }
        HashMap map = new HashMap(8);
        map.put(0, Long.valueOf(Constants.Network.MAX_PAYLOAD_SIZE));
        ImmutableList immutableList2 = q.n;
        map.put(2, (Long) immutableList2.get(iArr[0]));
        map.put(3, (Long) q.o.get(iArr[1]));
        map.put(4, (Long) q.p.get(iArr[2]));
        map.put(5, (Long) q.q.get(iArr[3]));
        map.put(10, (Long) q.r.get(iArr[4]));
        map.put(9, (Long) q.s.get(iArr[5]));
        map.put(7, (Long) immutableList2.get(iArr[0]));
        this.f19641d = map;
        this.b = 2000;
        this.f19642e = com.google.android.exoplayer2.util.t.f19753a;
        this.f19639a = true;
    }

    public q a() {
        return new q((Context) this.f19640c, (HashMap) this.f19641d, this.b, (com.google.android.exoplayer2.util.t) this.f19642e, this.f19639a);
    }

    public com.google.android.gms.common.api.internal.r b() {
        com.google.android.gms.common.internal.c0.b(((com.google.android.gms.common.api.internal.s) this.f19640c) != null, "Must set register function");
        com.google.android.gms.common.internal.c0.b(((com.google.android.gms.common.api.internal.s) this.f19641d) != null, "Must set unregister function");
        com.google.android.gms.common.internal.c0.b(((com.google.android.gms.common.api.internal.o) this.f19642e) != null, "Must set holder");
        com.google.android.gms.common.api.internal.m mVarB = ((com.google.android.gms.common.api.internal.o) this.f19642e).b();
        com.google.android.gms.common.internal.c0.j(mVarB, "Key must not be null");
        return new com.google.android.gms.common.api.internal.r(new com.google.android.gms.common.api.internal.m0(this, (com.google.android.gms.common.api.internal.o) this.f19642e, this.f19639a, this.b), new com.google.android.gms.common.api.internal.n0(this, mVarB));
    }

    public void c(com.google.android.gms.common.api.internal.s sVar) {
        this.f19640c = sVar;
    }

    public void d(int i2) {
        this.b = i2;
    }

    public void e(com.google.android.gms.common.api.internal.s sVar) {
        this.f19641d = sVar;
    }

    public void f(com.google.android.gms.common.api.internal.o oVar) {
        this.f19642e = oVar;
    }

    public p() {
        this.b = 0;
        this.f19640c = null;
        this.f19639a = false;
        this.f19642e = -1;
        this.f19641d = ToolTip$AnimationType.FROM_MASTER_VIEW;
    }
}
