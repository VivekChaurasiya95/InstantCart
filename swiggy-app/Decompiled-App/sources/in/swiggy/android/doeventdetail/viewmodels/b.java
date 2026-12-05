package in.swiggy.android.doeventdetail.viewmodels;

import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.discovery.services.d;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dodineoutwidgets.viewmodels.e;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.OutLetTimingData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.m;
import in.swiggy.koordinates.compass.core.dataModels.q;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends e {
    public static final String Z1 = e.class.getSimpleName();
    public final in.swiggy.android.doeventdetail.usecases.a A;
    public final ObservableBoolean A0;
    public TimingsInfoData A1;
    public in.swiggy.android.repositories.interfaces.a B;
    public io.reactivex.internal.disposables.a C;
    public String C0;
    public String C1;
    public dagger.a D;
    public d E;
    public p F;
    public in.swiggy.android.dodineoutwidgets.viewmodels.footer.b G;
    public in.swiggy.android.dodineoutwidgets.viewmodels.footer.e H;
    public dagger.b I;
    public in.swiggy.android.analytics.interfaces.a J;
    public in.swiggy.android.analytics.impl.a K;
    public in.swiggy.android.analytics.firebase.b L;
    public in.swiggy.koordinates.compass.core.b M;
    public dagger.a N;
    public d0 O;
    public final ObservableBoolean P;
    public final ObservableArrayList Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableBoolean T;
    public String T1;
    public final f U;
    public String U1;
    public final HashMap V;
    public String V1;
    public final ObservableField W;
    public String W1;
    public int X;
    public final ObservableBoolean X1;
    public final ObservableField Y;
    public final in.swiggy.android.mxn.grid.helpers.f Y1;
    public u1 Z;
    public int c0;
    public String c1;
    public final String e1;
    public boolean g1;
    public final ObservableField p0;
    public LambdaSubscriber p1;
    public String x1;
    public String y1;
    public final String z;

    public b(String str, in.swiggy.android.doeventdetail.usecases.a aVar) {
        str.getClass();
        this.z = str;
        this.A = aVar;
        this.P = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.Q = observableArrayList;
        this.R = new ObservableField("");
        this.S = new ObservableField("");
        this.T = new ObservableBoolean(true);
        this.U = new f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.V = (HashMap) in.swiggy.android.doeventdetail.providers.a.f47042a.getF87262a();
        this.W = new ObservableField();
        this.X = -1;
        this.Y = new ObservableField(Boolean.FALSE);
        this.c0 = -1;
        this.p0 = new ObservableField("");
        this.A0 = new ObservableBoolean(false);
        this.C0 = "";
        this.c1 = "";
        this.e1 = "";
        this.C1 = "";
        this.T1 = "";
        this.U1 = "";
        this.V1 = "";
        this.W1 = "";
        this.X1 = new ObservableBoolean(false);
        this.Y1 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, str, null, null, 28);
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        super.O3();
        this.T.f(false);
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        super.P3();
        in.swiggy.android.analytics.gtm.b.d(this.z);
        in.swiggy.android.analytics.interfaces.a aVar = this.J;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        c cVarF = aVar.f(9999, this.z, "DO-Event-Detail-pageview", "-", JSONObjectInstrumentation.toString(new JSONObject(o0.b(new Pair("entry_source", p0.g(new Pair("screenName", ""), new Pair("widget_name", "")))))));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.J;
        if (aVar2 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        aVar2.p(cVarF);
        this.T.f(true);
        LambdaSubscriber lambdaSubscriber = this.p1;
        if (lambdaSubscriber != null) {
            io.reactivex.internal.disposables.a aVar3 = this.C;
            if (aVar3 == null) {
                Intrinsics.l("disposableContainer");
                throw null;
            }
            aVar3.a(lambdaSubscriber);
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.p1 = null;
        io.reactivex.disposables.b bVarL = ((in.swiggy.android.repositories.saveablecontexts.f) f4()).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new n(new a(this, 0), 24), new n(new u(27), 25));
        this.p1 = (LambdaSubscriber) bVarL;
        io.reactivex.internal.disposables.a aVar4 = this.C;
        if (aVar4 != null) {
            aVar4.b(bVarL);
        } else {
            Intrinsics.l("disposableContainer");
            throw null;
        }
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e
    public final String U3() {
        return "events_detail_page_load_error";
    }

    public final String c4() {
        Object next;
        in.swiggy.koordinates.compass.core.b bVar = this.M;
        if (bVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        q qVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (qVar instanceof l) {
            String str = ((l) qVar).f84868a;
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) f4()).p();
            listP.getClass();
            Iterator it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), str));
            Address address = (Address) next;
            if (address != null) {
                return address.getCity();
            }
        } else if (qVar instanceof m) {
            return ((m) qVar).f84869a.f84866c;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:117:0x021a  */
    /* JADX WARN: Code duplicated, block: B:119:0x022d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b0  */
    public final String d4() {
        String string;
        String title;
        String title2;
        String str;
        String string2;
        String string3;
        String title3;
        String string4;
        Date dateB;
        Calendar calendar;
        String string5;
        List listSplit$default;
        String str2;
        String string6;
        String strReplace;
        Pair pairC;
        Date dateB2;
        List<TextInfo> infoList;
        TextInfo textInfo;
        String title4;
        String string7;
        Pair pairC2;
        List<ContentBlockV2> contentBlock;
        ContentBlockV2 contentBlockV2;
        TextInfoV2 subText;
        String title5;
        String string8;
        TextInfoV2 textInfoV2;
        String title6;
        String string9;
        List listSplit$default2;
        String str3;
        String string10;
        Regex regex = in.swiggy.android.doeventdetail.viewmodels.events.a.f47067a;
        TimingsInfoData timingsInfoData = this.A1;
        String[] strArr = in.swiggy.android.doeventdetail.viewmodels.events.a.f47068c;
        if (timingsInfoData != null) {
            TimeZone timeZone = TimeZone.getDefault();
            Locale locale = in.swiggy.android.doeventdetail.viewmodels.events.a.f47069d;
            int i2 = Calendar.getInstance(locale).get(1);
            AdditionalInfoData additionalInfo = timingsInfoData.getAdditionalInfo();
            if (additionalInfo != null && (contentBlock = additionalInfo.getContentBlock()) != null && (contentBlockV2 = (ContentBlockV2) CollectionsKt.firstOrNull(contentBlock)) != null && (subText = contentBlockV2.getSubText()) != null && (title5 = subText.getTitle()) != null && (string8 = StringsKt.u0(title5).toString()) != null && (textInfoV2 = (TextInfoV2) CollectionsKt.firstOrNull(contentBlockV2.getTextInfoList())) != null && (title6 = textInfoV2.getTitle()) != null && (string9 = StringsKt.u0(title6).toString()) != null && (listSplit$default2 = StringsKt__StringsKt.split$default(string9, (String[]) Arrays.copyOf(strArr, strArr.length), false, 0, 6, null)) != null && (str3 = (String) CollectionsKt.firstOrNull(listSplit$default2)) != null && (string10 = StringsKt.u0(str3).toString()) != null) {
                timeZone.getClass();
                Date dateB3 = in.swiggy.android.doeventdetail.viewmodels.events.a.b(string8, string10, timeZone, i2);
                if (dateB3 != null) {
                    return in.swiggy.android.doeventdetail.viewmodels.events.a.a(dateB3);
                }
            }
            String title7 = timingsInfoData.getMessage().getTitle();
            if (title7 != null && (string7 = StringsKt.u0(title7).toString()) != null) {
                if (StringsKt.T(string7)) {
                    string7 = null;
                }
                if (string7 != null && (pairC2 = in.swiggy.android.doeventdetail.viewmodels.events.a.c(string7)) != null) {
                    String str4 = (String) pairC2.f87263a;
                    String str5 = (String) pairC2.b;
                    timeZone.getClass();
                    Date dateB4 = in.swiggy.android.doeventdetail.viewmodels.events.a.b(str4 + " " + i2, str5, timeZone, i2);
                    if (dateB4 != null) {
                        return in.swiggy.android.doeventdetail.viewmodels.events.a.a(dateB4);
                    }
                }
            }
            OutLetTimingData outletTiming = timingsInfoData.getOutletTiming();
            if (outletTiming == null || (infoList = outletTiming.getInfoList()) == null || (textInfo = (TextInfo) CollectionsKt.firstOrNull(infoList)) == null || (title4 = textInfo.getTitle()) == null || (string = StringsKt.u0(title4).toString()) == null) {
                TextInfoV2 text = timingsInfoData.getText();
                if (text == null || (title2 = text.getTitle()) == null) {
                    TextInfoV2 subText2 = timingsInfoData.getSubText();
                    string = (subText2 == null || (title = subText2.getTitle()) == null) ? null : StringsKt.u0(title).toString();
                    if (string != null) {
                    }
                } else {
                    string = StringsKt.u0(title2).toString();
                }
                if (!StringsKt.T(string)) {
                    if (StringsKt.K(string, "•", false) && (pairC = in.swiggy.android.doeventdetail.viewmodels.events.a.c(string)) != null) {
                        String str6 = (String) pairC.f87263a;
                        String str7 = (String) pairC.b;
                        timeZone.getClass();
                        dateB2 = in.swiggy.android.doeventdetail.viewmodels.events.a.b(str6 + " " + i2, str7, timeZone, i2);
                        if (dateB2 != null) {
                            return in.swiggy.android.doeventdetail.viewmodels.events.a.a(dateB2);
                        }
                    }
                    str = (String) CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default(string, (String[]) Arrays.copyOf(strArr, strArr.length), false, 0, 6, null));
                    if (str != null && (string2 = StringsKt.u0(str).toString()) != null) {
                        string3 = StringsKt.u0(x.t(in.swiggy.android.doeventdetail.viewmodels.events.a.f47067a.replace(string2, "$1"), "•", "", false)).toString();
                        if (StringsKt.T(string3)) {
                            string3 = null;
                        }
                        if (string3 != null) {
                            title3 = timingsInfoData.getMessage().getTitle();
                            if (title3 != null || (string5 = StringsKt.u0(title3).toString()) == null || (listSplit$default = StringsKt__StringsKt.split$default(string5, new String[]{"•"}, false, 0, 6, null)) == null || (str2 = (String) CollectionsKt.W(1, listSplit$default)) == null || (string6 = StringsKt.u0(str2).toString()) == null || (strReplace = in.swiggy.android.doeventdetail.viewmodels.events.a.b.replace(string6, "")) == null || (string4 = StringsKt.u0(strReplace).toString()) == null) {
                                string4 = in.swiggy.android.doeventdetail.viewmodels.events.a.f47070e;
                            } else {
                                if (StringsKt.T(string4)) {
                                    string4 = null;
                                }
                                if (string4 == null) {
                                    string4 = in.swiggy.android.doeventdetail.viewmodels.events.a.f47070e;
                                }
                            }
                            timeZone.getClass();
                            dateB = in.swiggy.android.doeventdetail.viewmodels.events.a.b(string3 + " " + i2, string4, timeZone, i2);
                            if (dateB != null) {
                                calendar = Calendar.getInstance(locale);
                                calendar.setTime(dateB);
                                if (dateB.getTime() < System.currentTimeMillis()) {
                                    calendar.add(1, 1);
                                }
                                Date time = calendar.getTime();
                                time.getClass();
                                return in.swiggy.android.doeventdetail.viewmodels.events.a.a(time);
                            }
                        }
                    }
                }
            } else if (!StringsKt.T(string)) {
                if (StringsKt.K(string, "•", false)) {
                    String str8 = (String) pairC.f87263a;
                    String str9 = (String) pairC.b;
                    timeZone.getClass();
                    dateB2 = in.swiggy.android.doeventdetail.viewmodels.events.a.b(str8 + " " + i2, str9, timeZone, i2);
                    if (dateB2 != null) {
                        return in.swiggy.android.doeventdetail.viewmodels.events.a.a(dateB2);
                    }
                }
                str = (String) CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default(string, (String[]) Arrays.copyOf(strArr, strArr.length), false, 0, 6, null));
                if (str != null) {
                    string3 = StringsKt.u0(x.t(in.swiggy.android.doeventdetail.viewmodels.events.a.f47067a.replace(string2, "$1"), "•", "", false)).toString();
                    if (StringsKt.T(string3)) {
                        string3 = null;
                    }
                    if (string3 != null) {
                        title3 = timingsInfoData.getMessage().getTitle();
                        if (title3 != null) {
                            string4 = in.swiggy.android.doeventdetail.viewmodels.events.a.f47070e;
                        } else {
                            string4 = in.swiggy.android.doeventdetail.viewmodels.events.a.f47070e;
                        }
                        timeZone.getClass();
                        dateB = in.swiggy.android.doeventdetail.viewmodels.events.a.b(string3 + " " + i2, string4, timeZone, i2);
                        if (dateB != null) {
                            calendar = Calendar.getInstance(locale);
                            calendar.setTime(dateB);
                            if (dateB.getTime() < System.currentTimeMillis()) {
                                calendar.add(1, 1);
                            }
                            Date time2 = calendar.getTime();
                            time2.getClass();
                            return in.swiggy.android.doeventdetail.viewmodels.events.a.a(time2);
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void e4() {
        this.o.f(false);
        this.P.f(true);
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar = this.G;
        if (bVar == null) {
            Intrinsics.l("dineoutRdpFooterViewModel");
            throw null;
        }
        bVar.o.f(false);
        bVar.n.f(0);
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar = this.H;
        if (eVar == null) {
            Intrinsics.l("dineoutRdpFooterViewModelV2");
            throw null;
        }
        eVar.f46783j.f(false);
        ((ObservableInt) eVar.f46782i.getF87262a()).f(0);
        u1 u1Var = this.Z;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.Z = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new EventsDetailViewModel$getEventDetail$$inlined$ioScope$1(null, this), 2);
    }

    public final in.swiggy.android.repositories.interfaces.a f4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final void g4(String str) {
        String queryParameter;
        try {
            queryParameter = Uri.parse(str).getQueryParameter("scrollTo");
        } catch (Exception e2) {
            w.l(Z1, e2);
            queryParameter = null;
        }
        Integer num = (Integer) this.t.get(queryParameter);
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue != -1) {
            in.swiggy.android.doeventdetail.usecases.a aVar = this.A;
            aVar.f47059e.f(iIntValue);
            aVar.f47059e.b();
        }
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        a4(this.z);
        e4();
        this.y = new a(this, 2);
        this.w = new in.swiggy.address.formV2.ui.buildingPhoto.e(this, 5);
        this.x = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 5);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        this.T.f(false);
        LambdaSubscriber lambdaSubscriber = this.p1;
        if (lambdaSubscriber != null) {
            io.reactivex.internal.disposables.a aVar = this.C;
            if (aVar == null) {
                Intrinsics.l("disposableContainer");
                throw null;
            }
            aVar.a(lambdaSubscriber);
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.p1 = null;
        this.Y1.l();
        this.y = null;
        this.w = null;
        this.x = null;
        Iterator<T> it = this.Q.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
    }
}
