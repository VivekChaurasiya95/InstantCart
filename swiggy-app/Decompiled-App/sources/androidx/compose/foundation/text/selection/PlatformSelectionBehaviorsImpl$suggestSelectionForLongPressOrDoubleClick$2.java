package androidx.compose.foundation.text.selection;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", l = {369, 159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/textclassifier/TextClassifier;", "Landroidx/compose/ui/text/a1;", "<anonymous>", "(Landroid/view/textclassifier/TextClassifier;)Landroidx/compose/ui/text/a1;"}, k = 3, mv = {2, 1, 0})
final class PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2 extends SuspendLambda implements Function2<TextClassifier, kotlin.coroutines.d<? super androidx.compose.ui.text.a1>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f5060a;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f5061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CharSequence f5065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f5066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5067i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(long j2, p pVar, CharSequence charSequence, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f5065g = charSequence;
        this.f5066h = j2;
        this.f5067i = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2 platformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2 = new PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(this.f5066h, this.f5067i, this.f5065g, dVar);
        platformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2.f5064f = obj;
        return platformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2) create(androidx.appcompat.app.c0.d(obj), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j2;
        kotlinx.coroutines.sync.c cVar;
        p pVar;
        TextSelection textSelection;
        CharSequence charSequence;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5063e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            TextClassifier textClassifierD = androidx.appcompat.app.c0.d(this.f5064f);
            long j3 = this.f5066h;
            int iF = androidx.compose.ui.text.a1.f(j3);
            int iE = androidx.compose.ui.text.a1.e(j3);
            CharSequence charSequence2 = this.f5065g;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, iF, iE);
            p pVar2 = this.f5067i;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(pVar2.c());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifierD.suggestSelection(defaultLocales.build());
            long jE = com.facebook.appevents.j.e(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            if (i3 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.f5062d = jE;
                this.f5063e = 2;
                if (p.a(this.f5067i, this.f5065g, jE, textClassifierD, this) != coroutineSingletons) {
                    j2 = jE;
                }
            } else {
                cVar = pVar2.f5189e;
                this.f5064f = textSelectionSuggestSelection;
                this.f5060a = cVar;
                this.b = pVar2;
                this.f5061c = charSequence2;
                this.f5062d = jE;
                this.f5063e = 1;
                if (cVar.a(this) != coroutineSingletons) {
                    pVar = pVar2;
                    textSelection = textSelectionSuggestSelection;
                    charSequence = charSequence2;
                    j2 = jE;
                    TextClassification textClassification = textSelection.getTextClassification();
                    textClassification.getClass();
                    ((w2) pVar.f5191g).setValue(new j0(charSequence, j2, textClassification));
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            j2 = this.f5062d;
            charSequence = this.f5061c;
            pVar = this.b;
            cVar = this.f5060a;
            textSelection = (TextSelection) this.f5064f;
            kotlin.l.b(obj);
            try {
                TextClassification textClassification2 = textSelection.getTextClassification();
                textClassification2.getClass();
                ((w2) pVar.f5191g).setValue(new j0(charSequence, j2, textClassification2));
            } finally {
                cVar.e(null);
            }
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = this.f5062d;
            kotlin.l.b(obj);
        }
        return new androidx.compose.ui.text.a1(j2);
    }
}
