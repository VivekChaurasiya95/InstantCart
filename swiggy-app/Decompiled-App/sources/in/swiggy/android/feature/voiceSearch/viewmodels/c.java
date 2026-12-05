package in.swiggy.android.feature.voiceSearch.viewmodels;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.speech.SpeechRecognizer;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.voiceSearch.data.VoiceSearchStates;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchutils.analytics.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public long A;
    public f B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f50645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f50646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.voiceSearch.b f50647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f50648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f50649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f50651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.k f50652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f50653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f50654m;
    public final String n;
    public String o;
    public SpeechRecognizer p;
    public final Intent q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public boolean v;
    public long w;
    public Function2 x;
    public boolean y;
    public boolean z;

    public c(SharedPreferences sharedPreferences, k kVar, in.swiggy.android.feature.voiceSearch.b bVar, in.swiggy.android.differentialapps.b bVar2) {
        sharedPreferences.getClass();
        kVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.f50645d = sharedPreferences;
        this.f50646e = kVar;
        this.f50647f = bVar;
        this.f50648g = bVar2;
        MutableLiveData mutableLiveData = new MutableLiveData(VoiceSearchStates.VOICE_BEGINNING);
        this.f50653l = mutableLiveData;
        this.f50654m = mutableLiveData;
        this.n = androidx.compose.ui.unit.a.g();
        this.o = "";
        this.q = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.r = new MutableLiveData("");
        this.s = new MutableLiveData("");
        this.t = new MutableLiveData("");
        this.u = new MutableLiveData(EmptyList.f87280a);
        this.v = true;
        this.w = 2500L;
        this.x = new in.swiggy.android.dosplitbill.presentation.ui.c(7);
        this.z = true;
    }

    public final LinkedHashMap R3(String str, boolean z) {
        LinkedHashMap linkedHashMapI = null;
        if (z) {
            Pair pair = new Pair("bl", "IM");
            in.swiggy.android.instamart.repository.k kVar = this.f50652k;
            if (kVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strF = kVar.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            Pair pair2 = new Pair("storeId", strF);
            if (str == null) {
                str = "-";
            }
            Pair pair3 = new Pair("query", str);
            Pair pair4 = new Pair("trackingId", this.n);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            ArrayList arrayList = this.f50649h;
            aVar.getClass();
            linkedHashMapI = p0.i(pair, pair2, pair3, pair4, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
        }
        return linkedHashMapI == null ? new LinkedHashMap() : linkedHashMapI;
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50650i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventLogger");
        throw null;
    }

    public final String T3() {
        String str = this.o;
        boolean zE = Intrinsics.e(str, "menu");
        k kVar = this.f50646e;
        return ((zE || Intrinsics.e(str, "menu-search")) ? kVar.getString(i.voice_search_error_repeat) : kVar.getString(i.voice_search_error)).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    public final void U3() {
        String string;
        final int i2 = 1;
        this.v = true;
        VoiceSearchStates voiceSearchStates = VoiceSearchStates.VOICE_BEGINNING;
        voiceSearchStates.getClass();
        this.b.setValue(new l(Boolean.TRUE));
        this.f50653l.setValue(voiceSearchStates);
        String str = this.o;
        MutableLiveData mutableLiveData = this.t;
        MutableLiveData mutableLiveData2 = this.r;
        k kVar = this.f50646e;
        switch (str) {
            case "store-menu-search-suggestion-instamart":
            case "store-menu-pre-search-instamart":
            case "store-menu-instamart":
                mutableLiveData2.setValue(kVar.getString(i.voice_search_try_again));
                if (this.y) {
                    string = kVar.getString(i.voice_search_listening_suggestions);
                } else {
                    string = kVar.getString(i.voice_search_ex_im);
                }
                mutableLiveData.setValue(string);
                break;
            case "menu":
            case "menu-search":
                mutableLiveData2.setValue(kVar.getString(i.voice_search_try_listening));
                break;
            case "store-menu-search-instamart":
                mutableLiveData2.setValue(kVar.getString(i.voice_search_try_again));
                if (this.y) {
                    string = kVar.getString(i.voice_search_listening_suggestions);
                } else {
                    string = kVar.getString(i.voice_search_ex_im);
                }
                mutableLiveData.setValue(string);
                break;
            default:
                mutableLiveData2.setValue(kVar.getString(i.voice_search_try_again));
                mutableLiveData.setValue(((in.swiggy.android.differentialapps.c) this.f50648g).f41486a.getString(i.voice_search_ex));
                break;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f50651j;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).H()) {
            this.w += 10000;
        }
        final int i3 = 0;
        com.bumptech.glide.f.n(this.w, new Function0(this) { // from class: in.swiggy.android.feature.voiceSearch.viewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        cVar2.X3(false);
                        break;
                    default:
                        cVar2.c4();
                        break;
                }
                return Unit.f87273a;
            }
        });
        this.A = System.currentTimeMillis();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f50651j;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
            com.bumptech.glide.f.n(10000L, new Function0(this) { // from class: in.swiggy.android.feature.voiceSearch.viewmodels.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    c cVar3 = this.b;
                    switch (i4) {
                        case 0:
                            cVar3.X3(false);
                            break;
                        default:
                            cVar3.c4();
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        } else {
            c4();
        }
        this.z = true;
    }

    public final void V3(String str, boolean z) {
        str.getClass();
        this.o = str;
        Context applicationContext = this.f50647f.f50634a.requireContext().getApplicationContext();
        applicationContext.getClass();
        SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(applicationContext);
        speechRecognizerCreateSpeechRecognizer.getClass();
        this.p = speechRecognizerCreateSpeechRecognizer;
        Intent intent = this.q;
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        intent.putExtra("android.speech.extra.LANGUAGE", Locale.getDefault());
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        SpeechRecognizer speechRecognizer = this.p;
        if (speechRecognizer != null) {
            speechRecognizer.setRecognitionListener(new b(this, z));
        } else {
            Intrinsics.l("speechRecognizer");
            throw null;
        }
    }

    public final void W3(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new VoiceSearchHalfFragmentViewModel$launchDeeplink$1(z, this, str, str2, z2, null), 3);
    }

    public final void X3(boolean z) {
        if (this.v) {
            boolean z2 = this.y;
            k kVar = this.f50646e;
            this.r.setValue((z2 && z) ? kVar.getString(i.shopping_list_listening) : kVar.getString(i.voice_search_listening));
            e4(VoiceSearchStates.VOICE_LISTENING);
        }
    }

    public final void Y3(f fVar) {
        this.B = fVar;
    }

    public final void Z3(in.swiggy.android.dls.compose.filterchip.c cVar) {
        this.x = cVar;
    }

    public final void a4(ArrayList arrayList) {
        this.f50649h = arrayList;
    }

    public final void b4(boolean z) {
        this.y = z;
    }

    public final void c4() {
        try {
            SpeechRecognizer speechRecognizer = this.p;
            if (speechRecognizer != null) {
                speechRecognizer.startListening(this.q);
            } else {
                Intrinsics.l("speechRecognizer");
                throw null;
            }
        } catch (SecurityException e2) {
            w.l(c.class.getSimpleName(), e2);
        }
    }

    public final void d4() {
        SpeechRecognizer speechRecognizer = this.p;
        if (speechRecognizer == null) {
            Intrinsics.l("speechRecognizer");
            throw null;
        }
        speechRecognizer.setRecognitionListener(null);
        SpeechRecognizer speechRecognizer2 = this.p;
        if (speechRecognizer2 != null) {
            speechRecognizer2.stopListening();
        } else {
            Intrinsics.l("speechRecognizer");
            throw null;
        }
    }

    public final void e4(VoiceSearchStates voiceSearchStates) {
        voiceSearchStates.getClass();
        this.b.setValue(new l(Boolean.TRUE));
        this.f50653l.setValue(voiceSearchStates);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        SpeechRecognizer speechRecognizer = this.p;
        if (speechRecognizer != null) {
            try {
                speechRecognizer.setRecognitionListener(null);
                SpeechRecognizer speechRecognizer2 = this.p;
                if (speechRecognizer2 == null) {
                    Intrinsics.l("speechRecognizer");
                    throw null;
                }
                speechRecognizer2.stopListening();
                SpeechRecognizer speechRecognizer3 = this.p;
                if (speechRecognizer3 != null) {
                    speechRecognizer3.destroy();
                } else {
                    Intrinsics.l("speechRecognizer");
                    throw null;
                }
            } catch (Exception e2) {
                w.l(c.class.getSimpleName(), e2);
            }
        }
    }
}
