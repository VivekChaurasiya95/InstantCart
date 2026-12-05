package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.instamart.giftcard.customization.data.n;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.InputType;
import in.swiggy.android.compose.screen.host.RecipientOption;
import in.swiggy.android.compose.screen.host.RecipientToggleCard;
import in.swiggy.android.compose.screen.host.RecipientType;
import in.swiggy.android.compose.screen.host.TextInput;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.compose.screen.host.ThemeMessage;
import in.swiggy.android.compose.screen.host.ThemeSelectorCard;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.data.o;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GiftCardCustomizationLaunchParams f33364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f33365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f33366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f33367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f33368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f33369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f33370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f33371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.compose.instamart.giftcard.customization.a f33372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f33373m;
    public final e0 n;
    public final j0 o;
    public final d0 p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public boolean t;
    public String u;
    public boolean v;
    public boolean w;

    public j(GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams, n nVar, y yVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.koordinates.compass.core.b bVar, dagger.a aVar3, dagger.b bVar2) {
        Object objR3;
        List list;
        giftCardCustomizationLaunchParams.getClass();
        yVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        jVar.getClass();
        bVar.getClass();
        aVar3.getClass();
        bVar2.getClass();
        this.f33364d = giftCardCustomizationLaunchParams;
        this.f33365e = nVar;
        this.f33366f = yVar;
        this.f33367g = aVar;
        this.f33368h = jVar;
        this.f33369i = bVar;
        this.f33370j = aVar3;
        this.f33371k = bVar2;
        this.f33372l = new in.swiggy.android.compose.instamart.giftcard.customization.a(aVar2);
        CustomizeItemWidget customizeItemWidget = giftCardCustomizationLaunchParams.f33177c;
        if (customizeItemWidget != null) {
            l lVarV3 = V3();
            objR3 = R3(customizeItemWidget, null, (lVarV3 == null || (list = lVarV3.p) == null) ? null : (o) CollectionsKt.firstOrNull(list));
        } else {
            objR3 = d.f33359a;
        }
        q0 q0VarA = kotlinx.coroutines.flow.i.a(objR3);
        this.f33373m = q0VarA;
        this.n = kotlinx.coroutines.flow.i.d(q0VarA);
        j0 j0VarB = k.b(0, 1, null, 5);
        this.o = j0VarB;
        this.p = kotlinx.coroutines.flow.i.c(j0VarB);
        this.q = LazyKt.lazy(new h(this, 0));
        this.r = LazyKt.lazy(new h(this, 1));
        this.s = LazyKt.lazy(new h(this, 2));
        this.u = "";
    }

    public static String T3(String str) {
        Object failure;
        if (StringsKt.T(str)) {
            return "Enter a valid mobile number";
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(new Regex("^[6-9]\\d{9}$").f(str));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        if (((Boolean) failure).booleanValue()) {
            return null;
        }
        return "Enter a valid mobile number";
    }

    public static String U3(String str) {
        if (str.length() > 40) {
            return "Max 40 characters allowed";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0157  */
    /* JADX WARN: Code duplicated, block: B:107:0x015a  */
    /* JADX WARN: Code duplicated, block: B:109:0x015d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0169  */
    /* JADX WARN: Code duplicated, block: B:118:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0182  */
    /* JADX WARN: Code duplicated, block: B:122:0x0185  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:194:0x0240  */
    /* JADX WARN: Code duplicated, block: B:197:0x024a  */
    /* JADX WARN: Code duplicated, block: B:234:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:237:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:243:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:244:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:246:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:248:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:249:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:251:0x02e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0320  */
    /* JADX WARN: Code duplicated, block: B:270:0x032d  */
    /* JADX WARN: Code duplicated, block: B:273:0x033f A[LOOP:3: B:268:0x0327->B:273:0x033f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x0349  */
    /* JADX WARN: Code duplicated, block: B:278:0x034c  */
    /* JADX WARN: Code duplicated, block: B:280:0x034f  */
    /* JADX WARN: Code duplicated, block: B:283:0x0355  */
    /* JADX WARN: Code duplicated, block: B:285:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:286:0x035a A[DONT_INVERT, PHI: r10
  0x035a: PHI (r10v20 boolean) = (r10v22 boolean), (r10v22 boolean), (r10v23 boolean) binds: [B:284:0x0356, B:285:0x0358, B:281:0x0352] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:287:0x035c  */
    /* JADX WARN: Code duplicated, block: B:288:0x035f  */
    /* JADX WARN: Code duplicated, block: B:290:0x0363  */
    /* JADX WARN: Code duplicated, block: B:292:0x036b  */
    /* JADX WARN: Code duplicated, block: B:293:0x036d  */
    /* JADX WARN: Code duplicated, block: B:295:0x0370  */
    /* JADX WARN: Code duplicated, block: B:296:0x0372 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x0374 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x0376  */
    /* JADX WARN: Code duplicated, block: B:299:0x0379  */
    /* JADX WARN: Code duplicated, block: B:305:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:312:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:331:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:? A[LOOP:9: B:36:0x0078->B:333:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x00c4 A[EDGE_INSN: B:336:0x00c4->B:54:0x00c4 BREAK  A[LOOP:10: B:42:0x0096->B:337:0x0096, LOOP_LABEL: LOOP:10: B:42:0x0096->B:337:0x0096], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:? A[LOOP:11: B:48:0x00ae->B:340:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[PHI: r6
  0x008c: PHI (r6v6 java.lang.String) = (r6v4 java.lang.String), (r6v0 java.lang.String) binds: [B:55:0x00c6, B:332:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102  */
    /* JADX WARN: Code duplicated, block: B:82:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x011d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0129  */
    /* JADX WARN: Code duplicated, block: B:93:0x012c  */
    /* JADX WARN: Code duplicated, block: B:95:0x012f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0140  */
    public final b R3(CustomizeItemWidget customizeItemWidget, b bVar, o oVar) {
        String str;
        ThemeSelectorCard themeSelectorCard;
        String str2;
        ArrayList arrayList;
        Iterator it;
        Object next;
        ThemeMap themeMap;
        String str3;
        Iterator it2;
        Iterator it3;
        String str4;
        String lowerCase;
        RecipientType recipientType;
        RecipientToggleCard recipientToggleCard;
        Iterator it4;
        Object next2;
        RecipientOption recipientOption;
        RecipientType recipientType2;
        Iterator it5;
        Object next3;
        RecipientOption recipientOption2;
        RecipientOption recipientOption3;
        String strD;
        String str5;
        String strU3;
        String str6;
        boolean z;
        String strB;
        String strU4;
        String str7;
        boolean z2;
        String str8;
        String str9;
        boolean z3;
        Iterator it6;
        String str10;
        Object next4;
        ThemeMessage themeMessage;
        String str11;
        boolean z4;
        boolean z5;
        String str12;
        String str13;
        ThemeMessage themeMessage2;
        Iterator it7;
        Object next5;
        ThemeMessage themeMessage3;
        String str14 = "";
        if (bVar != null) {
            str = bVar.b;
            ArrayList arrayList2 = customizeItemWidget.f33905g;
            if (arrayList2.isEmpty()) {
                str = null;
                break;
            }
            Iterator it8 = arrayList2.iterator();
            do {
                if (!it8.hasNext()) {
                    str = null;
                    break;
                }
            } while (!Intrinsics.e(((ThemeMap) it8.next()).f34605a, str));
            if (str == null) {
                if (oVar != null && (str = oVar.f52318d) != null && !StringsKt.T(str)) {
                    ArrayList arrayList3 = customizeItemWidget.f33905g;
                    if (arrayList3.isEmpty()) {
                        str = null;
                        break;
                    }
                    Iterator it9 = arrayList3.iterator();
                    do {
                        if (!it9.hasNext()) {
                            str = null;
                            break;
                        }
                    } while (!Intrinsics.e(((ThemeMap) it9.next()).f34605a, str));
                } else {
                    str = null;
                    break;
                }
                if (str == null) {
                    customizeItemWidget.getClass();
                    themeSelectorCard = customizeItemWidget.b;
                    str2 = themeSelectorCard.f34611c;
                    arrayList = customizeItemWidget.f33905g;
                    if (arrayList.isEmpty()) {
                        it = themeSelectorCard.b.iterator();
                        loop10: while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            str3 = (String) next;
                            if (arrayList.isEmpty()) {
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    if (Intrinsics.e(((ThemeMap) it2.next()).f34605a, str3)) {
                                        break loop10;
                                    }
                                }
                            }
                        }
                        str2 = (String) next;
                        if (str2 == null) {
                            themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
                            if (themeMap != null) {
                                str = themeMap.f34605a;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "";
                            }
                        } else {
                            str = str2;
                        }
                    } else {
                        it3 = arrayList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                it = themeSelectorCard.b.iterator();
                                loop10: while (true) {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    str3 = (String) next;
                                    if (arrayList.isEmpty()) {
                                        it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            if (Intrinsics.e(((ThemeMap) it2.next()).f34605a, str3)) {
                                                break loop10;
                                                break loop10;
                                            }
                                        }
                                    }
                                }
                                str2 = (String) next;
                                if (str2 == null) {
                                    themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
                                    if (themeMap != null) {
                                        str = themeMap.f34605a;
                                    } else {
                                        str = null;
                                    }
                                    if (str == null) {
                                        str = "";
                                    }
                                }
                            } else if (Intrinsics.e(((ThemeMap) it3.next()).f34605a, str2)) {
                            }
                            str = str2;
                        }
                    }
                }
            }
        } else {
            if (oVar != null) {
                str = null;
                break;
            }
            str = null;
            break;
            if (str == null) {
                customizeItemWidget.getClass();
                themeSelectorCard = customizeItemWidget.b;
                str2 = themeSelectorCard.f34611c;
                arrayList = customizeItemWidget.f33905g;
                if (arrayList.isEmpty()) {
                    it = themeSelectorCard.b.iterator();
                    loop10: while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        str3 = (String) next;
                        if (arrayList.isEmpty()) {
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.e(((ThemeMap) it2.next()).f34605a, str3)) {
                                    break loop10;
                                    break loop10;
                                }
                            }
                        }
                    }
                    str2 = (String) next;
                    if (str2 == null) {
                        themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
                        if (themeMap != null) {
                            str = themeMap.f34605a;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = str2;
                    }
                } else {
                    it3 = arrayList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            it = themeSelectorCard.b.iterator();
                            loop10: while (true) {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                str3 = (String) next;
                                if (arrayList.isEmpty()) {
                                    it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        if (Intrinsics.e(((ThemeMap) it2.next()).f34605a, str3)) {
                                            break loop10;
                                            break loop10;
                                        }
                                    }
                                }
                            }
                            str2 = (String) next;
                            if (str2 == null) {
                                themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
                                if (themeMap != null) {
                                    str = themeMap.f34605a;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    str = "";
                                }
                            }
                        } else if (Intrinsics.e(((ThemeMap) it3.next()).f34605a, str2)) {
                        }
                        str = str2;
                    }
                }
            }
        }
        if (bVar == null) {
            if (oVar != null) {
                str4 = oVar.f52321g;
            } else {
                str4 = null;
            }
            if (str4 != null) {
                lowerCase = str4.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                switch (lowerCase) {
                    case "myself":
                        recipientType = RecipientType.MYSELF;
                        break;
                    case "someone_else":
                        recipientType = RecipientType.SOMEONE_ELSE;
                        break;
                    case "self":
                        recipientType = RecipientType.MYSELF;
                        break;
                    case "other":
                        recipientType = RecipientType.SOMEONE_ELSE;
                        break;
                    default:
                        recipientType = null;
                        break;
                }
            } else {
                recipientType = null;
            }
            if (recipientType == null) {
                customizeItemWidget.getClass();
                recipientToggleCard = customizeItemWidget.f33901c;
                it4 = recipientToggleCard.b.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        recipientOption3 = (RecipientOption) next2;
                        if (recipientOption3.f34560c || recipientOption3.f34559a == RecipientType.INVALID) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                recipientOption = (RecipientOption) next2;
                if (recipientOption != null) {
                    recipientType2 = recipientOption.f34559a;
                } else {
                    recipientType2 = null;
                }
                if (recipientType2 == null) {
                    it5 = recipientToggleCard.b.iterator();
                    do {
                        if (it5.hasNext()) {
                            next3 = it5.next();
                        } else {
                            next3 = null;
                        }
                        recipientOption2 = (RecipientOption) next3;
                        if (recipientOption2 != null) {
                            recipientType = recipientOption2.f34559a;
                        } else {
                            recipientType = null;
                        }
                        if (recipientType == null) {
                            recipientType = RecipientType.MYSELF;
                        }
                    } while (((RecipientOption) next3).f34559a == RecipientType.INVALID);
                    recipientOption2 = (RecipientOption) next3;
                    if (recipientOption2 != null) {
                        recipientType = recipientOption2.f34559a;
                    } else {
                        recipientType = null;
                    }
                    if (recipientType == null) {
                        recipientType = RecipientType.MYSELF;
                    }
                } else {
                    recipientType = recipientType2;
                }
            }
        } else {
            recipientType = bVar.f33347c;
            if (recipientType == RecipientType.INVALID) {
                recipientType = null;
            }
            if (recipientType == null) {
                if (oVar != null) {
                    str4 = oVar.f52321g;
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    lowerCase = str4.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    switch (lowerCase) {
                        case -1059117320:
                            if (lowerCase.equals("myself")) {
                                recipientType = RecipientType.MYSELF;
                            } else {
                                recipientType = null;
                            }
                            break;
                        case -40933274:
                            if (lowerCase.equals("someone_else")) {
                                recipientType = RecipientType.SOMEONE_ELSE;
                            } else {
                                recipientType = null;
                            }
                            break;
                        case 3526476:
                            if (lowerCase.equals("self")) {
                                recipientType = RecipientType.MYSELF;
                            } else {
                                recipientType = null;
                            }
                            break;
                        case 106069776:
                            if (lowerCase.equals("other")) {
                                recipientType = RecipientType.SOMEONE_ELSE;
                            } else {
                                recipientType = null;
                            }
                            break;
                        default:
                            recipientType = null;
                            break;
                    }
                } else {
                    recipientType = null;
                }
                if (recipientType == null) {
                    customizeItemWidget.getClass();
                    recipientToggleCard = customizeItemWidget.f33901c;
                    it4 = recipientToggleCard.b.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next2 = it4.next();
                            recipientOption3 = (RecipientOption) next2;
                            if (recipientOption3.f34560c) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    recipientOption = (RecipientOption) next2;
                    if (recipientOption != null) {
                        recipientType2 = recipientOption.f34559a;
                    } else {
                        recipientType2 = null;
                    }
                    if (recipientType2 == null) {
                        it5 = recipientToggleCard.b.iterator();
                        do {
                            if (it5.hasNext()) {
                                next3 = it5.next();
                            } else {
                                next3 = null;
                            }
                            recipientOption2 = (RecipientOption) next3;
                            if (recipientOption2 != null) {
                                recipientType = recipientOption2.f34559a;
                            } else {
                                recipientType = null;
                            }
                            if (recipientType == null) {
                                recipientType = RecipientType.MYSELF;
                            }
                        } while (((RecipientOption) next3).f34559a == RecipientType.INVALID);
                        recipientOption2 = (RecipientOption) next3;
                        if (recipientOption2 != null) {
                            recipientType = recipientOption2.f34559a;
                        } else {
                            recipientType = null;
                        }
                        if (recipientType == null) {
                            recipientType = RecipientType.MYSELF;
                        }
                    } else {
                        recipientType = recipientType2;
                    }
                }
            }
        }
        String str15 = customizeItemWidget.f33902d.f34550a;
        boolean z6 = customizeItemWidget.a(recipientType) != null;
        in.swiggy.android.repositories.interfaces.a aVar = this.f33367g;
        if (bVar != null) {
            strD = bVar.f33349e;
            if (strD.length() <= 0) {
                strD = null;
            }
            if (strD == null) {
                if (oVar != null || (strD = oVar.f52316a) == null || StringsKt.T(strD)) {
                    strD = null;
                }
                if (strD == null && (recipientType != RecipientType.MYSELF || !z6 || (strD = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).D()) == null)) {
                    strD = "";
                }
            }
        } else {
            if (oVar != null) {
                strD = null;
            } else {
                strD = null;
            }
            if (strD == null) {
                strD = "";
            }
        }
        String str16 = bVar != null ? bVar.f33350f : null;
        boolean z7 = bVar != null ? bVar.f33351g : false;
        if (bVar != null) {
            str5 = bVar.f33352h;
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 == null) {
                if (oVar != null) {
                    str5 = oVar.f52319e;
                } else {
                    str5 = null;
                }
                if (str5 == null) {
                    str5 = "";
                }
            }
        } else {
            if (oVar != null) {
                str5 = oVar.f52319e;
            } else {
                str5 = null;
            }
            if (str5 == null) {
                str5 = "";
            }
        }
        if (bVar == null || (strU3 = bVar.f33353i) == null) {
            strU3 = U3(str5);
        }
        boolean z8 = bVar != null ? bVar.f33354j : false;
        List listC = customizeItemWidget.c(recipientType);
        if ((listC instanceof Collection) && listC.isEmpty()) {
            str6 = str14;
            z = false;
        } else {
            Iterator it10 = listC.iterator();
            while (true) {
                if (it10.hasNext()) {
                    str6 = str14;
                    if (((TextInput) it10.next()).f34601c == InputType.SENDER_NAME) {
                        z = true;
                    } else {
                        str14 = str6;
                    }
                } else {
                    str6 = str14;
                    z = false;
                }
            }
        }
        if (bVar != null) {
            strB = bVar.f33355k;
            if (strB.length() <= 0) {
                strB = null;
            }
            if (strB == null) {
                if (z || (strB = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).B()) == null) {
                    strB = str6;
                }
            }
        } else if (z) {
            strB = str6;
        } else {
            strB = str6;
        }
        if (bVar == null || (strU4 = bVar.f33356l) == null) {
            strU4 = U3(strB);
        }
        boolean z9 = bVar != null ? bVar.f33357m : false;
        List listI = in.swiggy.android.widget.instamart.item.kit.marker.c.I(customizeItemWidget, str);
        if (oVar == null || (str7 = oVar.f52317c) == null || StringsKt.T(str7)) {
            str7 = null;
        }
        String str17 = strU4;
        if (bVar != null) {
            str9 = bVar.o;
            z2 = z8;
            if (str9 != null) {
                List list = listI;
                str8 = str;
                if ((list instanceof Collection) && list.isEmpty()) {
                    str9 = null;
                } else {
                    Iterator it11 = list.iterator();
                    do {
                        if (!it11.hasNext()) {
                            str9 = null;
                        }
                    } while (!Intrinsics.e(((ThemeMessage) it11.next()).f34609a, str9));
                }
                if (str9 == null) {
                }
                if (bVar == null || str7 == null) {
                    z3 = false;
                } else {
                    List list2 = listI;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        z3 = false;
                    } else {
                        Iterator it12 = list2.iterator();
                        while (true) {
                            if (it12.hasNext()) {
                                ThemeMessage themeMessage4 = (ThemeMessage) it12.next();
                                Iterator it13 = it12;
                                if (Intrinsics.e(themeMessage4.f34609a, str9) && Intrinsics.e(themeMessage4.b, str7)) {
                                    z3 = true;
                                } else {
                                    it12 = it13;
                                }
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
                it6 = listI.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next4 = it6.next();
                        str10 = str7;
                        if (!Intrinsics.e(((ThemeMessage) next4).f34609a, str9)) {
                            str7 = str10;
                        }
                    } else {
                        str10 = str7;
                        next4 = null;
                    }
                }
                themeMessage = (ThemeMessage) next4;
                if (themeMessage != null) {
                    str11 = themeMessage.b;
                } else {
                    str11 = null;
                }
                if (bVar != null) {
                    z4 = true;
                    if (bVar.p) {
                        if (str9 != null) {
                            z5 = z4;
                        } else {
                            z5 = false;
                        }
                    }
                    if (bVar != null) {
                        str12 = bVar.n;
                        if (str12.length() > 0) {
                            str13 = str12;
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            str11 = str13;
                        } else if (str10 == null) {
                            str11 = str10;
                        } else if (str11 == null) {
                            str11 = str6;
                        }
                    } else if (str10 == null) {
                        str11 = str10;
                    } else if (str11 == null) {
                        str11 = str6;
                    }
                    return new b(customizeItemWidget, str8, recipientType, str15, strD, str16, z7, str5, strU3, z2, strB, str17, z9, b0.I(customizeItemWidget.f33903e.f34549a.b, str11), str9, z5, false, null);
                }
                z4 = true;
                if (z3 && str10 != null) {
                    z5 = false;
                } else if (str9 != null) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                if (bVar != null) {
                    str12 = bVar.n;
                    if (str12.length() > 0) {
                        str13 = str12;
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        str11 = str13;
                    } else if (str10 == null) {
                        str11 = str10;
                    } else if (str11 == null) {
                        str11 = str6;
                    }
                } else if (str10 == null) {
                    str11 = str10;
                } else if (str11 == null) {
                    str11 = str6;
                }
                return new b(customizeItemWidget, str8, recipientType, str15, strD, str16, z7, str5, strU3, z2, strB, str17, z9, b0.I(customizeItemWidget.f33903e.f34549a.b, str11), str9, z5, false, null);
            }
            if (str7 != null) {
                it7 = listI.iterator();
                do {
                    if (it7.hasNext()) {
                        next5 = it7.next();
                    } else {
                        next5 = null;
                    }
                    themeMessage3 = (ThemeMessage) next5;
                    if (themeMessage3 != null) {
                        str9 = themeMessage3.f34609a;
                    } else {
                        str9 = null;
                    }
                } while (!Intrinsics.e(((ThemeMessage) next5).b, str7));
                themeMessage3 = (ThemeMessage) next5;
                if (themeMessage3 != null) {
                    str9 = themeMessage3.f34609a;
                } else {
                    str9 = null;
                }
            } else {
                str9 = null;
            }
            if (str9 == null) {
                themeMessage2 = (ThemeMessage) CollectionsKt.firstOrNull(listI);
                if (themeMessage2 != null) {
                    str9 = themeMessage2.f34609a;
                } else {
                    str9 = null;
                }
            }
            if (bVar == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            it6 = listI.iterator();
            while (true) {
                if (it6.hasNext()) {
                    next4 = it6.next();
                    str10 = str7;
                    if (!Intrinsics.e(((ThemeMessage) next4).f34609a, str9)) {
                        str7 = str10;
                    }
                } else {
                    str10 = str7;
                    next4 = null;
                }
            }
            themeMessage = (ThemeMessage) next4;
            if (themeMessage != null) {
                str11 = themeMessage.b;
            } else {
                str11 = null;
            }
            if (bVar != null) {
                z4 = true;
                if (bVar.p) {
                    if (str9 != null) {
                        z5 = z4;
                    } else {
                        z5 = false;
                    }
                }
                if (bVar != null) {
                    str12 = bVar.n;
                    if (str12.length() > 0) {
                        str13 = str12;
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        str11 = str13;
                    } else if (str10 == null) {
                        str11 = str10;
                    } else if (str11 == null) {
                        str11 = str6;
                    }
                } else if (str10 == null) {
                    str11 = str10;
                } else if (str11 == null) {
                    str11 = str6;
                }
                return new b(customizeItemWidget, str8, recipientType, str15, strD, str16, z7, str5, strU3, z2, strB, str17, z9, b0.I(customizeItemWidget.f33903e.f34549a.b, str11), str9, z5, false, null);
            }
            z4 = true;
            if (z3) {
                if (str9 != null) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
            } else if (str9 != null) {
                z5 = z4;
            } else {
                z5 = false;
            }
            if (bVar != null) {
                str12 = bVar.n;
                if (str12.length() > 0) {
                    str13 = str12;
                } else {
                    str13 = null;
                }
                if (str13 != null) {
                    str11 = str13;
                } else if (str10 == null) {
                    str11 = str10;
                } else if (str11 == null) {
                    str11 = str6;
                }
            } else if (str10 == null) {
                str11 = str10;
            } else if (str11 == null) {
                str11 = str6;
            }
            return new b(customizeItemWidget, str8, recipientType, str15, strD, str16, z7, str5, strU3, z2, strB, str17, z9, b0.I(customizeItemWidget.f33903e.f34549a.b, str11), str9, z5, false, null);
        }
        z2 = z8;
        str8 = str;
        if (str7 != null) {
            it7 = listI.iterator();
            do {
                if (it7.hasNext()) {
                    next5 = it7.next();
                } else {
                    next5 = null;
                }
                themeMessage3 = (ThemeMessage) next5;
                if (themeMessage3 != null) {
                    str9 = themeMessage3.f34609a;
                } else {
                    str9 = null;
                }
            } while (!Intrinsics.e(((ThemeMessage) next5).b, str7));
            themeMessage3 = (ThemeMessage) next5;
            if (themeMessage3 != null) {
                str9 = themeMessage3.f34609a;
            } else {
                str9 = null;
            }
        } else {
            str9 = null;
        }
        if (str9 == null) {
            themeMessage2 = (ThemeMessage) CollectionsKt.firstOrNull(listI);
            if (themeMessage2 != null) {
                str9 = themeMessage2.f34609a;
            } else {
                str9 = null;
            }
        }
        if (bVar == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        it6 = listI.iterator();
        while (true) {
            if (it6.hasNext()) {
                next4 = it6.next();
                str10 = str7;
                if (!Intrinsics.e(((ThemeMessage) next4).f34609a, str9)) {
                    str7 = str10;
                }
            } else {
                str10 = str7;
                next4 = null;
            }
        }
        themeMessage = (ThemeMessage) next4;
        if (themeMessage != null) {
            str11 = themeMessage.b;
        } else {
            str11 = null;
        }
        if (bVar != null) {
            z4 = true;
            if (bVar.p) {
                if (str9 != null) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
            }
            if (bVar != null) {
                str12 = bVar.n;
                if (str12.length() > 0) {
                    str13 = str12;
                } else {
                    str13 = null;
                }
                if (str13 != null) {
                    str11 = str13;
                } else if (str10 == null) {
                    str11 = str10;
                } else if (str11 == null) {
                    str11 = str6;
                }
            } else if (str10 == null) {
                str11 = str10;
            } else if (str11 == null) {
                str11 = str6;
            }
            return new b(customizeItemWidget, str8, recipientType, str15, strD, str16, z7, str5, strU3, z2, strB, str17, z9, b0.I(customizeItemWidget.f33903e.f34549a.b, str11), str9, z5, false, null);
        }
        z4 = true;
        if (z3) {
            if (str9 != null) {
                z5 = z4;
            } else {
                z5 = false;
            }
        } else if (str9 != null) {
            z5 = z4;
        } else {
            z5 = false;
        }
        if (bVar != null) {
            str12 = bVar.n;
            if (str12.length() > 0) {
                str13 = str12;
            } else {
                str13 = null;
            }
            if (str13 != null) {
                str11 = str13;
            } else if (str10 == null) {
                str11 = str10;
            } else if (str11 == null) {
                str11 = str6;
            }
        } else if (str10 == null) {
            str11 = str10;
        } else if (str11 == null) {
            str11 = str6;
        }
        return new b(customizeItemWidget, str8, recipientType, str15, strD, str16, z7, str5, strU3, z2, strB, str17, z9, b0.I(customizeItemWidget.f33903e.f34549a.b, str11), str9, z5, false, null);
    }

    public final void S3() {
        String itemId;
        String str;
        Variation variation;
        GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams = this.f33364d;
        boolean z = giftCardCustomizationLaunchParams.b;
        q0 q0Var = this.f33373m;
        if (!z || !(q0Var.getValue() instanceof b)) {
            q0Var.getClass();
            q0Var.l(null, d.f33359a);
        }
        l lVarV3 = V3();
        String str2 = "";
        if (lVarV3 == null || (variation = lVarV3.f52274c) == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        this.u = itemId;
        if (lVarV3 != null) {
            String str3 = lVarV3.f52273a;
        }
        if (lVarV3 != null && (str = lVarV3.f52276e) != null) {
            str2 = str;
        }
        if (lVarV3 == null && !this.w) {
            this.w = true;
            this.v = true;
            this.f33366f.P((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f33369i).f85010f.getValue());
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new GiftCardCustomizationViewModel$load$1(this, null), 3);
            return;
        }
        in.swiggy.android.compose.instamart.giftcard.customization.a aVar = this.f33372l;
        aVar.getClass();
        aVar.f33183f = itemId;
        aVar.f33184g = str2;
        ArrayList arrayList = giftCardCustomizationLaunchParams.f33178d;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        aVar.f33185h = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new GiftCardCustomizationViewModel$load$2(this, lVarV3, null), 3);
    }

    public final l V3() {
        in.swiggy.android.imCart.e0 cart = this.f33366f.getCart();
        Object obj = null;
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        if (c0Var == null) {
            return null;
        }
        for (Object obj2 : c0Var.f52017a.b) {
            if (Intrinsics.e(((l) obj2).f52274c.getSpinId(), this.f33364d.f33176a)) {
                obj = obj2;
                break;
            }
        }
        return (l) obj;
    }

    public final void W3() {
        Object value;
        Object objA;
        q0 q0Var = this.f33373m;
        Object value2 = q0Var.getValue();
        b bVar = value2 instanceof b ? (b) value2 : null;
        if (bVar == null || !in.swiggy.android.widget.multisizemxn.item.n.q(bVar) || bVar.q) {
            return;
        }
        do {
            value = q0Var.getValue();
            objA = (e) value;
            if (objA instanceof b) {
                objA = b.a((b) objA, null, null, null, null, false, null, null, false, null, null, false, null, null, false, true, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
            }
        } while (!q0Var.j(value, objA));
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new GiftCardCustomizationViewModel$save$$inlined$ioScope$1(null, this, bVar), 2);
    }

    public final void X3(Function1 function1) {
        q0 q0Var;
        Object value;
        e eVar;
        do {
            q0Var = this.f33373m;
            value = q0Var.getValue();
            eVar = (e) value;
            if (eVar instanceof b) {
                eVar = (e) function1.invoke(eVar);
            }
        } while (!q0Var.j(value, eVar));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new GiftCardCustomizationViewModel$observeCartStateForSync$1(this, null), 3);
        S3();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Lazy lazy = this.s;
        if (lazy.isInitialized()) {
            in.swiggy.android.compose.instamart.error.b bVar = (in.swiggy.android.compose.instamart.error.b) lazy.getF87262a();
            bVar.d();
            bVar.f33143a.a();
        }
    }
}
