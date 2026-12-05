package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public interface y1 {
    boolean a();

    long b(o oVar, o oVar2, o oVar3);

    default o d(o oVar, o oVar2, o oVar3) {
        return f(b(oVar, oVar2, oVar3), oVar, oVar2, oVar3);
    }

    o f(long j2, o oVar, o oVar2, o oVar3);

    o g(long j2, o oVar, o oVar2, o oVar3);
}
