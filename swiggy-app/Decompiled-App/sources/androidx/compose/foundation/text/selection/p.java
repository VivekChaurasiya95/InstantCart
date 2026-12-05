package androidx.compose.foundation.text.selection;

import android.app.RemoteAction;
import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.z2;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f5186a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SelectedTextType f5187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.intl.b f5188d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextClassifier f5190f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f5189e = kotlinx.coroutines.sync.d.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f5191g = androidx.compose.runtime.t.p(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f5192h = new Object();

    public p(CoroutineContext coroutineContext, Context context, SelectedTextType selectedTextType, androidx.compose.ui.text.intl.b bVar) {
        this.f5186a = coroutineContext;
        this.b = context;
        this.f5187c = selectedTextType;
        this.f5188d = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object a(p pVar, CharSequence charSequence, long j2, TextClassifier textClassifier, ContinuationImpl continuationImpl) {
        PlatformSelectionBehaviorsImpl$classifyText$1 platformSelectionBehaviorsImpl$classifyText$1;
        long j3;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        kotlinx.coroutines.sync.c cVar;
        TextClassification textClassificationClassifyText;
        long j4;
        CharSequence charSequence3;
        kotlinx.coroutines.sync.c cVar2 = pVar.f5189e;
        h1 h1Var = pVar.f5191g;
        if (continuationImpl instanceof PlatformSelectionBehaviorsImpl$classifyText$1) {
            platformSelectionBehaviorsImpl$classifyText$1 = (PlatformSelectionBehaviorsImpl$classifyText$1) continuationImpl;
            int i2 = platformSelectionBehaviorsImpl$classifyText$1.f5048g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                platformSelectionBehaviorsImpl$classifyText$1.f5048g = i2 - Integer.MIN_VALUE;
            } else {
                platformSelectionBehaviorsImpl$classifyText$1 = new PlatformSelectionBehaviorsImpl$classifyText$1(pVar, continuationImpl);
            }
        } else {
            platformSelectionBehaviorsImpl$classifyText$1 = new PlatformSelectionBehaviorsImpl$classifyText$1(pVar, continuationImpl);
        }
        Object obj = platformSelectionBehaviorsImpl$classifyText$1.f5046e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = platformSelectionBehaviorsImpl$classifyText$1.f5048g;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                platformSelectionBehaviorsImpl$classifyText$1.f5043a = charSequence;
                platformSelectionBehaviorsImpl$classifyText$1.b = textClassifier;
                platformSelectionBehaviorsImpl$classifyText$1.f5044c = cVar2;
                j3 = j2;
                platformSelectionBehaviorsImpl$classifyText$1.f5045d = j3;
                platformSelectionBehaviorsImpl$classifyText$1.f5048g = 1;
                if (cVar2.a(platformSelectionBehaviorsImpl$classifyText$1) != coroutineSingletons) {
                    charSequence2 = charSequence;
                    textClassifier2 = textClassifier;
                    cVar = cVar2;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                j3 = platformSelectionBehaviorsImpl$classifyText$1.f5045d;
                cVar = platformSelectionBehaviorsImpl$classifyText$1.f5044c;
                textClassifier2 = (TextClassifier) platformSelectionBehaviorsImpl$classifyText$1.b;
                charSequence2 = platformSelectionBehaviorsImpl$classifyText$1.f5043a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = platformSelectionBehaviorsImpl$classifyText$1.f5045d;
                cVar2 = platformSelectionBehaviorsImpl$classifyText$1.f5044c;
                textClassificationClassifyText = (TextClassification) platformSelectionBehaviorsImpl$classifyText$1.b;
                charSequence3 = platformSelectionBehaviorsImpl$classifyText$1.f5043a;
                kotlin.l.b(obj);
            }
            try {
                ((w2) h1Var).setValue(new j0(charSequence3, j4, textClassificationClassifyText));
                return Unit.f87273a;
            } finally {
                cVar2.e(null);
            }
            j0 j0Var = (j0) ((w2) h1Var).getValue();
            if (j0Var != null) {
                z2 z2Var = r.f5209a;
                if (androidx.compose.ui.text.a1.b(j3, j0Var.a()) && Intrinsics.e(charSequence2, j0Var.b())) {
                    Unit unit = Unit.f87273a;
                    cVar.e(null);
                    return unit;
                }
            }
            cVar.e(null);
            o.a();
            textClassificationClassifyText = textClassifier2.classifyText(n.a(charSequence2, androidx.compose.ui.text.a1.f(j3), androidx.compose.ui.text.a1.e(j3)).setDefaultLocales(pVar.c()).build());
            platformSelectionBehaviorsImpl$classifyText$1.f5043a = charSequence2;
            platformSelectionBehaviorsImpl$classifyText$1.b = textClassificationClassifyText;
            platformSelectionBehaviorsImpl$classifyText$1.f5044c = cVar2;
            platformSelectionBehaviorsImpl$classifyText$1.f5045d = j3;
            platformSelectionBehaviorsImpl$classifyText$1.f5048g = 2;
            if (cVar2.a(platformSelectionBehaviorsImpl$classifyText$1) != coroutineSingletons) {
                j4 = j3;
                charSequence3 = charSequence2;
                ((w2) h1Var).setValue(new j0(charSequence3, j4, textClassificationClassifyText));
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }

    public final void b(androidx.compose.foundation.text.contextmenu.builder.a aVar, String str, long j2, u0 u0Var) {
        kotlinx.coroutines.sync.c cVar = this.f5189e;
        TextClassification textClassification = null;
        if (cVar.g()) {
            j0 j0Var = (j0) ((w2) this.f5191g).getValue();
            TextClassification textClassificationC = (j0Var != null && androidx.compose.ui.text.a1.b(j2, j0Var.a()) && Intrinsics.e(str, j0Var.b())) ? j0Var.c() : null;
            cVar.e(null);
            textClassification = textClassificationC;
        }
        if (textClassification == null) {
            u0Var.invoke(aVar);
            return;
        }
        boolean zIsEmpty = textClassification.getActions().isEmpty();
        Object obj = this.f5192h;
        if (!zIsEmpty) {
            org.slf4j.helpers.g.i0(aVar, obj, textClassification, 0);
        } else if (androidx.compose.foundation.text.contextmenu.internal.z.A(textClassification)) {
            org.slf4j.helpers.g.i0(aVar, obj, textClassification, -1);
        }
        u0Var.invoke(aVar);
        List<RemoteAction> actions = textClassification.getActions();
        int size = actions.size();
        for (int i2 = 0; i2 < size; i2++) {
            actions.get(i2);
            if (i2 > 0) {
                org.slf4j.helpers.g.i0(aVar, obj, textClassification, i2);
            }
        }
    }

    public final LocaleList c() {
        androidx.compose.ui.text.intl.b bVar = this.f5188d;
        return bVar != null ? androidx.compose.foundation.text.contextmenu.internal.z.Z(bVar) : new LocaleList(((androidx.compose.ui.text.intl.a) androidx.compose.ui.text.intl.c.f8546a.p().f8545a.get(0)).f8543a);
    }
}
