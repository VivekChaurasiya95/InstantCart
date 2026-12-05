package in.swiggy.android.dochatbot.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.deeplinks.processor.ChatBotScreenLinkProcessor;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.dochatbot.model.MessageType;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends in.swiggy.android.mvvm.aarch.a {
    public in.swiggy.android.dochatbot.events.f A;
    public boolean A0;
    public List A1;
    public final Lazy B;
    public IFeatureFlags C;
    public boolean C0;
    public boolean C1;
    public in.swiggy.android.commonsui.utils.dls.j D;
    public in.swiggy.android.commonsui.utils.dls.i E;
    public final ObservableInt F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public ObservableArrayList I;
    public final ObservableInt J;
    public final ObservableInt K;
    public final ObservableInt L;
    public final ObservableInt M;
    public final ObservableInt N;
    public final ObservableInt O;
    public final ObservableInt P;
    public final ObservableField Q;
    public final ObservableBoolean R;
    public final in.swiggy.android.dls.titleBar.delegate.f S;
    public in.swiggy.android.listingkit.f T;
    public boolean T1;
    public final MutableLiveData U;
    public a U1;
    public final MutableLiveData V;
    public boolean V1;
    public final ObservableField W;
    public in.swiggy.android.dochatbot.usecase.a W1;
    public final MutableLiveData X;
    public long X1;
    public final MutableLiveData Y;
    public long Y1;
    public final MutableLiveData Z;
    public final w Z1;
    public final w a2;
    public final u b2;
    public final MutableLiveData c0;
    public final MutableLiveData c1;
    public boolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f45682d;
    public u1 d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f45683e;
    public final MutableLiveData e1;
    public u1 e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c f45684f;
    public final v f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f45685g;
    public final ObservableField g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f45686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f45687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f45688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f45689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.donetwork.repositories.a f45690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.donetwork.repositories.b f45691m;
    public final in.swiggy.android.analytics.newrelic.b n;
    public final in.swiggy.android.dochatbot.mapper.a o;
    public AIBotParams p;
    public final MutableLiveData p0;
    public final List p1;
    public final int q;
    public final MutableLiveData r;
    public final Lazy s;
    public String t;
    public String u;
    public BusinessLine v;
    public final ObservableInt w;
    public final ObservableInt x;
    public final ObservableField x1;
    public final Lazy y;
    public final ObservableField y1;
    public in.swiggy.android.viewmodelfactoryutils.l z;

    public x(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2, in.swiggy.android.repositories.interfaces.a aVar, io.reactivex.internal.disposables.a aVar2, dagger.a aVar3, in.swiggy.koordinates.compass.core.b bVar, String str, in.swiggy.android.donetwork.repositories.a aVar4, in.swiggy.android.donetwork.repositories.b bVar2, in.swiggy.android.analytics.newrelic.b bVar3, in.swiggy.android.dochatbot.mapper.a aVar5) {
        kVar.getClass();
        cVar.getClass();
        cVar2.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar.getClass();
        str.getClass();
        aVar4.getClass();
        bVar2.getClass();
        bVar3.getClass();
        aVar5.getClass();
        this.f45682d = kVar;
        this.f45683e = cVar;
        this.f45684f = cVar2;
        this.f45685g = aVar;
        this.f45686h = aVar2;
        this.f45687i = aVar3;
        this.f45688j = bVar;
        this.f45689k = str;
        this.f45690l = aVar4;
        this.f45691m = bVar2;
        this.n = bVar3;
        this.o = aVar5;
        this.q = in.swiggy.android.dochatbot.f.do_bot_default_lottie;
        this.r = new MutableLiveData(Boolean.FALSE);
        this.s = LazyKt.lazy(new f(2));
        this.u = "BUSINESS_LINE_DINEOUT";
        this.v = BusinessLine.Dineout;
        byte b = 0;
        this.w = new ObservableInt(0);
        this.x = new ObservableInt(4);
        this.y = LazyKt.lazy(new r(this, 5));
        this.B = LazyKt.lazy(new r(this, 6));
        this.F = new ObservableInt(0);
        int i2 = 1;
        this.G = new ObservableBoolean(true);
        this.H = new ObservableBoolean(false);
        this.J = new ObservableInt(4);
        this.K = new ObservableInt(4);
        this.L = new ObservableInt(0);
        this.M = new ObservableInt(0);
        this.N = new ObservableInt();
        this.O = new ObservableInt(-1);
        this.P = new ObservableInt(0);
        this.Q = new ObservableField(kVar.f(in.swiggy.android.dochatbot.c.bg_bot_text_field));
        this.R = new ObservableBoolean(false);
        this.S = new in.swiggy.android.dls.titleBar.delegate.f(b, i2);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.U = mutableLiveData;
        this.V = mutableLiveData;
        this.W = new ObservableField("");
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.X = mutableLiveData2;
        this.Y = mutableLiveData2;
        this.Z = new MutableLiveData();
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.c0 = mutableLiveData3;
        this.p0 = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.c1 = mutableLiveData4;
        this.e1 = mutableLiveData4;
        this.g1 = new ObservableField();
        List listJ = a0.j("Hit me up...", "I can do wonders...");
        this.p1 = listJ;
        ObservableField observableField = new ObservableField();
        observableField.f(CollectionsKt.m0(listJ, Random.f87473a));
        this.x1 = observableField;
        this.y1 = new ObservableField();
        this.A1 = EmptyList.f87280a;
        this.Z1 = new w(this, b);
        this.a2 = new w(this, i2);
        this.b2 = new u(this);
        this.f2 = new v(this);
    }

    public static final void R3(x xVar, in.swiggy.android.dochatbot.model.a aVar) {
        ObservableInt observableInt = xVar.O;
        ObservableInt observableInt2 = xVar.N;
        if (CollectionsKt.d0(xVar.V3()) instanceof a) {
            xVar.V3().remove(xVar.V3().size() - 1);
        }
        ObservableArrayList observableArrayListV3 = xVar.V3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayListV3) {
            if (obj instanceof h) {
                arrayList.add(obj);
            }
        }
        h hVar = (h) CollectionsKt.d0(arrayList);
        if (hVar != null) {
        }
        observableInt2.f(xVar.V3().size() - 1);
        observableInt2.b();
        xVar.T1 = false;
        a aVar2 = new a(aVar, new r(xVar, 4));
        aVar2.f45623j = !xVar.C1;
        xVar.U1 = aVar2;
        xVar.V3().add(aVar2);
        ObservableArrayList observableArrayListV4 = xVar.V3();
        ObservableArrayList observableArrayListV5 = xVar.V3();
        ListIterator<T> listIterator = observableArrayListV5.listIterator(observableArrayListV5.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (((in.swiggy.android.mvvm.base.a) objPrevious) instanceof h) {
                observableInt.f(observableArrayListV4.indexOf(objPrevious));
                xVar.P.f(0);
                observableInt.b();
                return;
            }
        }
        com.google.gson.internal.c.u("List contains no element matching the predicate.");
    }

    public static final Object S3(x xVar, kotlin.coroutines.d dVar) {
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) xVar.f45688j).f85010f.getValue()).f84864a;
        in.swiggy.android.donetwork.repositories.dochatbot.a aVar = (in.swiggy.android.donetwork.repositories.dochatbot.a) xVar.y.getF87262a();
        String strValueOf = String.valueOf(xVar.e1.getValue());
        String str = xVar.u;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        AIBotParams aIBotParams = xVar.p;
        return aVar.a(strValueOf, str, d2, d3, aIBotParams != null ? aIBotParams.f45528a : null, aIBotParams != null ? aIBotParams.b : null, aIBotParams != null ? aIBotParams.f45531e : null, aIBotParams != null ? aIBotParams.f45532f : null, (ContinuationImpl) dVar);
    }

    public final in.swiggy.android.dochatbot.events.f T3() {
        in.swiggy.android.dochatbot.events.f fVar = this.A;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("analyticsHandler");
        throw null;
    }

    public final String U3(AIBotParams aIBotParams) {
        String str = aIBotParams.b;
        in.swiggy.android.donetwork.repositories.b bVar = this.f45691m;
        if (str == null || str.length() == 0) {
            if (bVar.f47198c == null) {
                bVar.f47198c = UUID.randomUUID().toString();
            }
            String str2 = bVar.f47198c;
            str2.getClass();
            return str2;
        }
        LinkedHashMap linkedHashMap = bVar.f47199d;
        str.getClass();
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, str + "_" + UUID.randomUUID());
        }
        Object obj = linkedHashMap.get(str);
        obj.getClass();
        return (String) obj;
    }

    public final ObservableArrayList V3() {
        ObservableArrayList observableArrayList = this.I;
        if (observableArrayList != null) {
            return observableArrayList;
        }
        Intrinsics.l(FirebaseAnalytics.Param.ITEMS);
        throw null;
    }

    public final void W3() {
        Object objPrevious;
        int iIndexOf;
        this.T1 = true;
        this.U1 = null;
        u1 u1Var = this.d2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        ObservableArrayList observableArrayListV3 = V3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayListV3) {
            if (obj instanceof a) {
                arrayList.add(obj);
            }
        }
        a aVar = (a) CollectionsKt.d0(arrayList);
        if (aVar != null && (iIndexOf = V3().indexOf(aVar)) != -1) {
            V3().remove(iIndexOf);
        }
        ObservableArrayList observableArrayListV4 = V3();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : observableArrayListV4) {
            if (obj2 instanceof h) {
                arrayList2.add(obj2);
            }
        }
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((h) objPrevious).f45649a.b != MessageType.USER);
        h hVar = (h) objPrevious;
        int i2 = 0;
        if (hVar != null) {
            c cVar = new c(hVar, new s(this, i2));
            ObservableArrayList observableArrayListV5 = V3();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : observableArrayListV5) {
                if (obj3 instanceof h) {
                    arrayList3.add(obj3);
                }
            }
            h hVar2 = (h) CollectionsKt.d0(arrayList3);
            if (hVar2 != null) {
            }
            V3().add(cVar);
        }
        this.K.f(4);
        this.c2 = false;
        d4();
        int size = V3().size() - 1;
        ObservableInt observableInt = this.N;
        observableInt.f(size);
        observableInt.b();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), o0.f88175a, null, new ChatBotScreenFragmentViewModel$handleApiError$3(this, hVar, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [in.swiggy.android.dochatbot.events.f] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final Object X3(in.swiggy.android.tejas.feature.listing.l lVar, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1 chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1;
        boolean z2;
        in.swiggy.android.tejas.feature.bot.e eVar;
        Throwable th;
        ?? arrayList;
        SearchLabel data;
        if (continuationImpl instanceof ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1) {
            chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1 = (ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1) continuationImpl;
            int i2 = chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.f45597d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.f45597d = i2 - Integer.MIN_VALUE;
            } else {
                chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1 = new ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1(this, continuationImpl);
            }
        } else {
            chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1 = new ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1(this, continuationImpl);
        }
        Object obj = chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.f45597d;
        Throwable th2 = null;
        if (i3 == 0) {
            kotlin.l.b(obj);
            this.V1 = false;
            z2 = z;
            chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.f45595a = z2;
            chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.f45597d = 1;
            List listF = lVar.f();
            if (listF != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listF) {
                    if (obj2 instanceof in.swiggy.android.tejas.feature.bot.e) {
                        arrayList2.add(obj2);
                    }
                }
                eVar = (in.swiggy.android.tejas.feature.bot.e) CollectionsKt.firstOrNull(arrayList2);
            } else {
                eVar = null;
            }
            MutableLiveData mutableLiveData = this.e1;
            MutableLiveData mutableLiveData2 = this.U;
            if (eVar != null) {
                List listA = eVar.b().a();
                ArrayList arrayList3 = new ArrayList(b0.q(listA, 10));
                int i4 = 0;
                for (Object obj3 : listA) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        Throwable th3 = th2;
                        a0.p();
                        throw th3;
                    }
                    in.swiggy.android.tejas.feature.bot.f fVar = (in.swiggy.android.tejas.feature.bot.f) obj3;
                    arrayList3.add(new in.swiggy.android.dochatbot.model.d(fVar.b(), fVar.a(), new e0(this, fVar.a(), i4, 6)));
                    th2 = th2;
                    i4 = i5;
                }
                th = th2;
                mutableLiveData2.setValue(arrayList3);
                MutableLiveData mutableLiveData3 = this.V;
                Iterable iterable = (List) mutableLiveData3.getValue();
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                Iterator it = iterable.iterator();
                int i6 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    in.swiggy.android.donetwork.repositories.b bVar = this.f45691m;
                    if (!zHasNext) {
                        List list = (List) mutableLiveData3.getValue();
                        Object objN0 = list != null ? CollectionsKt.n0(list) : th;
                        if (objN0 == null) {
                            objN0 = EmptyList.f87280a;
                        }
                        int i7 = 0;
                        for (Object obj4 : (Iterable) objN0) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                a0.p();
                                throw th;
                            }
                            in.swiggy.android.dochatbot.events.f fVarT3 = T3();
                            String str = ((in.swiggy.android.dochatbot.model.d) obj4).f45537a;
                            String strValueOf = String.valueOf(mutableLiveData.getValue());
                            String str2 = bVar.f47197a;
                            String str3 = this.t;
                            fVarT3.c(i7, 2, str, strValueOf, str2, this.f45689k, str3 == null ? "" : str3);
                            i7 = i8;
                        }
                        break;
                    }
                    Object next = it.next();
                    int i9 = i6 + 1;
                    if (i6 < 0) {
                        a0.p();
                        throw th;
                    }
                    in.swiggy.android.dochatbot.events.f fVarT4 = T3();
                    String str4 = ((in.swiggy.android.dochatbot.model.d) next).f45537a;
                    String strValueOf2 = String.valueOf(mutableLiveData.getValue());
                    String str5 = bVar.f47197a;
                    String str6 = this.t;
                    fVarT4.c(i6, 1, str4, strValueOf2, str5, this.f45689k, str6 == null ? "" : str6);
                    i6 = i9;
                }
            } else {
                th = null;
            }
            Collection collection = (List) mutableLiveData2.getValue();
            if (collection == null) {
                collection = EmptyList.f87280a;
            }
            Collection collection2 = collection;
            Iterable iterable2 = (List) mutableLiveData2.getValue();
            if (iterable2 == null) {
                iterable2 = EmptyList.f87280a;
            }
            mutableLiveData2.setValue(CollectionsKt.j0(iterable2, collection2));
            List list2 = (List) mutableLiveData2.getValue();
            if (list2 != null) {
                List list3 = list2;
                arrayList = new ArrayList(b0.q(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((in.swiggy.android.dochatbot.model.d) it2.next()).f45537a);
                }
            } else {
                arrayList = EmptyList.f87280a;
            }
            ?? r15 = arrayList;
            ?? T3 = T3();
            String strValueOf3 = String.valueOf(mutableLiveData.getValue());
            String str7 = this.t;
            T3.d(1, strValueOf3, this.f45689k, str7 == null ? "" : str7, r15);
            in.swiggy.android.dochatbot.events.f fVarT5 = T3();
            String strValueOf4 = String.valueOf(mutableLiveData.getValue());
            List listN0 = CollectionsKt.n0((Iterable) r15);
            String str8 = this.t;
            fVarT5.d(2, strValueOf4, this.f45689k, str8 == null ? "" : str8, listN0);
            List listI = lVar.i();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : listI) {
                if (obj5 instanceof in.swiggy.android.tejas.feature.bot.b) {
                    arrayList4.add(obj5);
                }
            }
            in.swiggy.android.tejas.feature.bot.b bVar2 = (in.swiggy.android.tejas.feature.bot.b) CollectionsKt.firstOrNull(arrayList4);
            if (bVar2 != null) {
                LabelEntity labelEntityB = bVar2.a().b();
                Object text = (labelEntityB == null || (data = labelEntityB.getData()) == null) ? th : data.getText();
                String lowerCase = (text != null ? text : "").toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                this.g1.f(CollectionsKt.b0(new Regex("(?<=[ .])").i(lowerCase), "", null, null, new in.swiggy.android.dls.compose.addbutton.u(16), 30));
                a4();
            }
            if (Unit.f87273a == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = chatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1.f45595a;
            kotlin.l.b(obj);
            z2 = z3;
        }
        this.r.setValue(Boolean.TRUE);
        this.G.f(false);
        if (z2) {
            this.c0.setValue(new in.swiggy.android.commons.utils.l(ChatBotScreenFragmentViewModel$LogoState.INITIAL_NO_ANIM));
        }
        return Unit.f87273a;
    }

    public final void Y3() {
        this.X.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dochatbot.events.d(false)));
        this.r.setValue(Boolean.FALSE);
    }

    public final void Z3(boolean z) {
        in.swiggy.android.tejas.feature.bot.a aVarA;
        LabelEntity labelEntityB;
        SearchLabel data;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        boolean z2 = this.c2;
        ObservableField observableField = this.y1;
        if (!z2) {
            in.swiggy.android.tejas.feature.bot.b bVar = (in.swiggy.android.tejas.feature.bot.b) observableField.b;
            String text = (bVar == null || (aVarA = bVar.a()) == null || (labelEntityB = aVarA.b()) == null || (data = labelEntityB.getData()) == null) ? null : data.getText();
            if (text != null && text.length() != 0) {
                this.d2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ChatBotScreenFragmentViewModel$onCuratingAnimationComplete$1(this, z, null), 3);
                return;
            }
        }
        if (observableField.b == null) {
            this.Y1 = System.currentTimeMillis();
            W3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a4() {
        in.swiggy.android.tejas.feature.bot.a aVarA;
        LabelEntity labelEntityB;
        SearchLabel data;
        if (this.C0) {
            return;
        }
        in.swiggy.android.dochatbot.events.f fVarT3 = T3();
        in.swiggy.android.tejas.feature.bot.b bVar = (in.swiggy.android.tejas.feature.bot.b) this.y1.b;
        String text = (bVar == null || (aVarA = bVar.a()) == null || (labelEntityB = aVarA.b()) == null || (data = labelEntityB.getData()) == null) ? null : data.getText();
        if (text == null) {
            text = "";
        }
        String str = (String) this.e1.getValue();
        if (str == null) {
            str = "";
        }
        int size = V3().size();
        String str2 = this.t;
        String str3 = str2 != null ? str2 : "";
        int i2 = fVarT3.f45521a;
        String str4 = this.f45689k;
        str4.getClass();
        switch (i2) {
            case 0:
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("welcome_text", text), new Pair("conversation_id", str), new Pair("num_of_messages", Integer.valueOf(size)))));
                string.getClass();
                fVarT3.b.p(fVarT3.b.i(str4, "-", "", "-", string, p0.c()));
                break;
            default:
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("welcome_text", text), new Pair("conversation_id", str), new Pair("num_of_messages", Integer.valueOf(size)))));
                string2.getClass();
                fVarT3.b.p(fVarT3.b.i(str4, "-", "", "-", string2, p0.c()));
                break;
        }
        this.C0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b4() {
        CharSequence charSequence;
        boolean z = this.A0;
        MutableLiveData mutableLiveData = this.X;
        MutableLiveData mutableLiveData2 = this.c0;
        if (!z && ((!this.H.b || (charSequence = (CharSequence) this.W.b) == null || charSequence.length() == 0) && V3().isEmpty())) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dochatbot.events.d(true)));
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(ChatBotScreenFragmentViewModel$LogoState.INITIAL_NO_ANIM));
            this.r.setValue(Boolean.TRUE);
            return;
        }
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dochatbot.events.d(false)));
        in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) mutableLiveData2.getValue();
        ChatBotScreenFragmentViewModel$LogoState chatBotScreenFragmentViewModel$LogoState = lVar != null ? (ChatBotScreenFragmentViewModel$LogoState) lVar.f32015a : null;
        ChatBotScreenFragmentViewModel$LogoState chatBotScreenFragmentViewModel$LogoState2 = ChatBotScreenFragmentViewModel$LogoState.FINAL_WITH_ANIM;
        if (chatBotScreenFragmentViewModel$LogoState != chatBotScreenFragmentViewModel$LogoState2) {
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(chatBotScreenFragmentViewModel$LogoState2));
        }
    }

    public final void c4() {
        this.x.f(!V3().isEmpty() ? 0 : 4);
    }

    public final void d4() {
        String str = (String) this.W.b;
        if (str == null) {
            str = "";
        }
        boolean zT0 = com.google.android.play.core.appupdate.b.t0(StringsKt.u0(str).toString());
        ObservableInt observableInt = this.J;
        if (zT0 || this.C1) {
            observableInt.f(4);
        } else {
            observableInt.f(0);
            this.K.f(4);
        }
    }

    public final void e4() {
        String str = (String) this.W.b;
        if (str == null) {
            str = "";
        }
        boolean zT0 = com.google.android.play.core.appupdate.b.t0(StringsKt.u0(str).toString());
        boolean z = this.H.b;
        in.swiggy.android.mvvm.services.k kVar = this.f45682d;
        ObservableField observableField = this.Q;
        if (!z && zT0) {
            observableField.f(kVar.f(in.swiggy.android.dochatbot.c.bg_bot_text_field));
            return;
        }
        observableField.f(kVar.f(in.swiggy.android.dochatbot.c.bg_bot_text_field_glow));
        this.f2.invoke(Integer.valueOf(V3().size() - 1), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String strH;
        BusinessLine businessLine;
        String string;
        Bundle bundle = this.f57508a;
        AIBotParams aIBotParams = bundle != null ? (AIBotParams) bundle.getParcelable(ChatBotScreenLinkProcessor.AI_BOT_PARAMS) : null;
        this.p = aIBotParams;
        String strU3 = U3(aIBotParams == null ? new AIBotParams() : aIBotParams);
        MutableLiveData mutableLiveData = this.c1;
        mutableLiveData.setValue(strU3);
        T value = mutableLiveData.getValue();
        value.getClass();
        String str = (String) value;
        LinkedHashMap linkedHashMap = this.f45690l.f47196a;
        Object observableArrayList = linkedHashMap.get(str);
        if (observableArrayList == null) {
            observableArrayList = new ObservableArrayList();
            linkedHashMap.put(str, observableArrayList);
        }
        this.I = (ObservableArrayList) observableArrayList;
        this.T = new in.swiggy.android.listingkit.f((List) V3(), (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        ObservableArrayList observableArrayListV3 = V3();
        in.swiggy.android.dochatbot.events.f fVarT3 = T3();
        String str2 = this.t;
        String str3 = str2 == null ? "" : str2;
        BusinessLine businessLine2 = this.v;
        in.swiggy.android.commonsui.utils.dls.j jVar = this.D;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.i iVar = this.E;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        this.W1 = new in.swiggy.android.dochatbot.usecase.a(observableArrayListV3, this.f45691m, this.N, fVarT3, this.f45689k, str3, this.f45682d, this.f45683e, businessLine2, this.n, jVar, iVar);
        Bundle bundle2 = this.f57508a;
        if (bundle2 == null || (string = bundle2.getString("business_line")) == null || (strH = in.swiggy.android.discovery.b.H(string)) == null) {
            strH = "BUSINESS_LINE_DINEOUT";
        }
        this.u = strH;
        if (strH.equals("BUSINESS_LINE_FOOD")) {
            businessLine = BusinessLine.Food;
        } else {
            businessLine = strH.equals("BUSINESS_LINE_INSTAMART") ? BusinessLine.Instamart : BusinessLine.Dineout;
        }
        this.v = businessLine;
        c4();
        if (aIBotParams != null) {
            String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("screen_name", aIBotParams.f45528a), new Pair("widget_name", aIBotParams.b), new Pair("bl", this.u))));
            string2.getClass();
            this.t = string2;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ChatBotScreenFragmentViewModel$handleChatHistory$1(this, aIBotParams, null), 3);
        in.swiggy.android.mvvm.services.k kVar = this.f45682d;
        this.F.f(kVar.p() + ((int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_12dp)));
        this.L.f(kVar.p() + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_90dp));
        this.M.f(kVar.p() + kVar.n(in.swiggy.android.dochatbot.b.dimen_16dp) + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_72dp));
        List list = this.p1;
        Random.Default r3 = Random.f87473a;
        Object objM0 = CollectionsKt.m0(list, r3);
        ObservableField observableField = this.x1;
        observableField.f(objM0);
        observableField.f(CollectionsKt.m0(list, r3));
        io.reactivex.j jVarObserveOn = this.f45684f.f58721d.subscribeOn(io.reactivex.schedulers.f.f86927c).observeOn(io.reactivex.android.schedulers.b.a());
        final s sVar = new s(this, 1);
        this.f45686h.b(jVarObserveOn.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.dochatbot.viewmodels.t
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                sVar.invoke(obj);
            }
        }));
        this.W.z(this.a2);
        this.H.z(this.Z1);
        in.swiggy.android.dochatbot.events.f fVarT4 = T3();
        String strValueOf = String.valueOf(observableField.b);
        String strValueOf2 = String.valueOf(this.e1.getValue());
        String str4 = this.t;
        String str5 = str4 != null ? str4 : "";
        int i2 = fVarT4.f45521a;
        String str6 = this.f45689k;
        str6.getClass();
        switch (i2) {
            case 0:
                String string3 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("message_bar_text", strValueOf), new Pair("conversation_id", strValueOf2))));
                string3.getClass();
                fVarT4.b.a(fVarT4.b.s(str6, "message-bar", "message-bar-impression", 9999, string3, p0.c()));
                return;
            default:
                String string4 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("message_bar_text", strValueOf), new Pair("conversation_id", strValueOf2))));
                string4.getClass();
                fVarT4.b.a(fVarT4.b.s(str6, "message-bar", "message-bar-impression", 9999, string4, p0.c()));
                return;
        }
    }
}
