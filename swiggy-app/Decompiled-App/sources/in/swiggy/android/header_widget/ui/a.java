package in.swiggy.android.header_widget.ui;

import androidx.compose.runtime.h1;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51857a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ a(int i2, h1 h1Var) {
        this.f51857a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f51857a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                StoryPhase storyPhase = (StoryPhase) obj;
                storyPhase.getClass();
                h1Var.setValue(storyPhase);
                break;
            case 1:
                CollapseReason collapseReason = (CollapseReason) obj;
                collapseReason.getClass();
                h1Var.setValue(collapseReason);
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h1Var.setValue(bool);
                break;
            default:
                Float f2 = (Float) obj;
                f2.floatValue();
                h1Var.setValue(f2);
                break;
        }
        return Unit.f87273a;
    }
}
