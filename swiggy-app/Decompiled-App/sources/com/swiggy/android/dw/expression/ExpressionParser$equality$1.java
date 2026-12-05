package com.swiggy.android.dw.expression;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ExpressionParser$equality$1 extends FunctionReferenceImpl implements Function0<l> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        m mVar = (m) this.receiver;
        mVar.getClass();
        return mVar.a(new ExpressionParser$comparison$1(0, mVar, m.class, FirebaseAnalytics.Param.TERM, "term()Lcom/swiggy/android/dw/expression/ExpressionNode;", 0), TokenType.GREATER, TokenType.GREATER_EQUAL, TokenType.LESS, TokenType.LESS_EQUAL);
    }
}
