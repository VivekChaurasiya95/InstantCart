package in.swiggy.android.discovery.viewmodels;

import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43266a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ k(int i2, Function2 function2) {
        this.f43266a = i2;
        this.b = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i2 = this.f43266a;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.commonsui.ui.view.quickfilter.d) function2).invoke(obj, obj2);
                break;
            default:
                int i3 = ChatBotScreenFragment.g1;
                ((in.swiggy.android.dls.compose.filterchip.c) function2).invoke(obj, obj2);
                break;
        }
    }
}
