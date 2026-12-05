package in.swiggy.android.dochatbot.viewmodels;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.runtime.s0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.random.Random;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q {
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object a(a aVar, DlsTextView dlsTextView, DlsTextView dlsTextView2, ContinuationImpl continuationImpl) {
        ChatBotScreenBindingAdapterKt$animateToNextPhrase$1 chatBotScreenBindingAdapterKt$animateToNextPhrase$1;
        Ref$IntRef ref$IntRef;
        int i2;
        String str;
        a aVar2 = aVar;
        DlsTextView dlsTextView3 = dlsTextView;
        if (continuationImpl instanceof ChatBotScreenBindingAdapterKt$animateToNextPhrase$1) {
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1 = (ChatBotScreenBindingAdapterKt$animateToNextPhrase$1) continuationImpl;
            int i3 = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45583f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45583f = i3 - Integer.MIN_VALUE;
            } else {
                chatBotScreenBindingAdapterKt$animateToNextPhrase$1 = new ChatBotScreenBindingAdapterKt$animateToNextPhrase$1(continuationImpl);
            }
        } else {
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1 = new ChatBotScreenBindingAdapterKt$animateToNextPhrase$1(continuationImpl);
        }
        Object obj = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45582e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45583f;
        if (i4 == 0) {
            kotlin.l.b(obj);
            int size = aVar2.f45620g.size();
            ref$IntRef = new Ref$IntRef();
            Random.f87473a.getClass();
            ref$IntRef.f87427a = Random.b.c(size);
            while (true) {
                i2 = ref$IntRef.f87427a;
                if (i2 != aVar2.f45621h) {
                    break;
                }
                Random.f87473a.getClass();
                ref$IntRef.f87427a = Random.b.c(size);
            }
            str = (String) aVar2.f45620g.get(i2);
            dlsTextView2.setText(str);
            dlsTextView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dlsTextView2.setTranslationY(50.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dlsTextView3, "translationY", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -50.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dlsTextView3, "alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(dlsTextView2, "translationY", 50.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(dlsTextView2, "alpha", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet2.setDuration(300L);
            animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(animatorSet, animatorSet2);
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45579a = aVar2;
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1.b = dlsTextView3;
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45580c = ref$IntRef;
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45581d = str;
            chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45583f = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(chatBotScreenBindingAdapterKt$animateToNextPhrase$1));
            mVar.t();
            p pVar = new p(0, animatorSet3, mVar, new Ref$BooleanRef());
            animatorSet3.addListener(pVar);
            animatorSet3.start();
            mVar.v(new s0(13, animatorSet3, pVar));
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45581d;
            Ref$IntRef ref$IntRef2 = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45580c;
            DlsTextView dlsTextView4 = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.b;
            a aVar3 = chatBotScreenBindingAdapterKt$animateToNextPhrase$1.f45579a;
            kotlin.l.b(obj);
            str = str2;
            ref$IntRef = ref$IntRef2;
            dlsTextView3 = dlsTextView4;
            aVar2 = aVar3;
        }
        aVar2.f45621h = ref$IntRef.f87427a;
        aVar2.f45616c.f(str);
        dlsTextView3.setTranslationY(50.0f);
        dlsTextView3.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        return Unit.f87273a;
    }

    public static final void b(TextView textView, boolean z, i iVar) {
        textView.getClass();
        iVar.getClass();
        if (z) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(textView, Haptic.Success);
            CharSequence text = textView.getText();
            List listSplit$default = StringsKt__StringsKt.split$default(text.toString(), new String[]{" "}, false, 0, 6, null);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            textView.setText("");
            Object tag = textView.getTag(in.swiggy.android.dochatbot.g.coroutine_job);
            d0 d0Var = tag instanceof d0 ? (d0) tag : null;
            if (d0Var != null) {
                try {
                    kotlinx.coroutines.n.h(d0Var, null);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("ChatBotScreenBindingAdapter", e2);
                }
            }
            textView.setTag(in.swiggy.android.dochatbot.g.coroutine_job, kotlinx.coroutines.n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(textView), null, null, new ChatBotScreenBindingAdapterKt$animateTextWordByWord$job$1(ref$IntRef, listSplit$default, text, textView, iVar, null), 3));
        }
    }

    public static final void c(DlsTextView dlsTextView, String str, in.swiggy.dls.do_component_kit.utils.e eVar) {
        SpannableStringBuilder spannableStringBuilderA;
        dlsTextView.getClass();
        if (str == null) {
            return;
        }
        Context context = dlsTextView.getContext();
        context.getClass();
        try {
            if (new Regex("<[^>]*<[^>]*>").a(str) || new Regex("<[^a-zA-Z/]").a(str)) {
                if (eVar != null) {
                    eVar.a(new Exception("Malformed HTML detected: contains invalid tag structure"));
                }
                in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
                eVar2.i(str);
                spannableStringBuilderA = eVar2.a(context);
            } else {
                spannableStringBuilderA = in.swiggy.android.widget.griddishfirst.view.di.a.J(str, context, eVar);
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e2);
            if (eVar != null) {
                eVar.a(e2);
            }
            in.swiggy.android.dls.span.e eVar3 = new in.swiggy.android.dls.span.e();
            eVar3.i(str);
            spannableStringBuilderA = eVar3.a(context);
        }
        dlsTextView.setText(spannableStringBuilderA);
    }

    public static final void d(FrameLayout frameLayout, a aVar) {
        frameLayout.getClass();
        if (aVar != null && aVar.f45617d.b) {
            if (aVar.f45622i || aVar.f45623j) {
                if (aVar.f45623j) {
                    aVar.f45615a.invoke();
                    return;
                }
                return;
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = frameLayout.findViewById(in.swiggy.android.dochatbot.d.currentText);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.f87429a = frameLayout.findViewById(in.swiggy.android.dochatbot.d.nextText);
            Object tag = frameLayout.getTag(in.swiggy.android.dochatbot.g.coroutine_job);
            g1 g1Var = tag instanceof g1 ? (g1) tag : null;
            if (g1Var != null) {
                try {
                    g1Var.e(null);
                } catch (Exception unused) {
                }
            }
            aVar.f45622i = true;
            aVar.f45618e.f(true);
            aVar.f45616c.f(aVar.f45620g.get(aVar.f45621h));
            androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(in.swiggy.android.commons.utils.f.c());
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            u1 u1VarW = kotlinx.coroutines.n.w(qVarA, kotlinx.coroutines.internal.m.f88127a, null, new ChatBotScreenBindingAdapterKt$setupVerticalScrollingText$job$1(aVar, ref$ObjectRef, ref$ObjectRef2, null), 2);
            aVar.b = u1VarW;
            frameLayout.setTag(in.swiggy.android.dochatbot.g.coroutine_job, u1VarW);
        }
    }
}
