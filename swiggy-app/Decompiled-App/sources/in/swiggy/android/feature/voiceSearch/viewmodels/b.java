package in.swiggy.android.feature.voiceSearch.viewmodels;

import android.os.Bundle;
import android.speech.RecognitionListener;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.f;
import com.facebook.appevents.j;
import in.swiggy.android.composer.feature.voiceSearch.data.VoiceSearchStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements RecognitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f50644a;
    public final /* synthetic */ boolean b;

    public b(c cVar, boolean z) {
        this.f50644a = cVar;
        this.b = z;
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final synchronized void onError(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c cVar = this.f50644a;
        long j2 = jCurrentTimeMillis - cVar.A;
        if (!cVar.z || j2 >= 500) {
            cVar.v = false;
            cVar.r.setValue(cVar.T3());
            this.f50644a.e4(VoiceSearchStates.VOICE_ERROR);
            if (!StringsKt.T(this.f50644a.o)) {
                c cVar2 = this.f50644a;
                String str = cVar2.o;
                boolean z = this.b;
                str.getClass();
                cVar2.S3().a(cVar2.S3().s(str, "impression-half-card-voice-search", cVar2.T3(), 9999, in.swiggy.android.searchutils.c.k(cVar2.B, null), cVar2.R3(null, z)));
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int i2, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(Bundle bundle) {
        bundle.getClass();
        ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
        stringArrayList.getClass();
        if (stringArrayList.size() > 0) {
            String strB0 = CollectionsKt.b0(stringArrayList, " ", null, null, null, 62);
            if (StringsKt.T(strB0)) {
                return;
            }
            this.f50644a.s.setValue(strB0);
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(Bundle bundle) {
        this.f50644a.z = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // android.speech.RecognitionListener
    public final void onResults(Bundle bundle) {
        ?? arrayList;
        List listSplit$default;
        c cVar = this.f50644a;
        MutableLiveData mutableLiveData = cVar.u;
        bundle.getClass();
        ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
        boolean z = false;
        String str = stringArrayList != null ? (String) j.K(0, stringArrayList) : null;
        if (!cVar.y) {
            if (str != null) {
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f50651j;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                boolean zH = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).H();
                boolean z2 = this.b;
                if (zH) {
                    f.n(10000L, new in.swiggy.address.v5.ui.map.j(cVar, str, z2, 7));
                } else {
                    cVar.W3(str, cVar.o, false, z2);
                }
            } else {
                str = "No results found";
            }
            cVar.r.postValue(str);
            cVar.v = false;
            cVar.e4(VoiceSearchStates.VOICE_COMPLETE);
            return;
        }
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"and"}, false, 0, 6, null)) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            List list = listSplit$default;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(StringsKt.u0((String) it.next()).toString());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((String) obj).length() > 0) {
                    arrayList3.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            for (Object obj2 : arrayList3) {
                String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (hashSet.add(lowerCase)) {
                    arrayList.add(obj2);
                }
            }
        }
        Collection collection = (List) mutableLiveData.getValue();
        if (collection == null) {
            collection = EmptyList.f87280a;
        }
        mutableLiveData.postValue(CollectionsKt.j0((Iterable) arrayList, collection));
        cVar.s.postValue("");
        List list2 = (List) mutableLiveData.getValue();
        if ((list2 != null ? list2.isEmpty() : true) && arrayList.isEmpty()) {
            z = true;
        }
        cVar.X3(!z);
        cVar.c4();
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(float f2) {
    }
}
