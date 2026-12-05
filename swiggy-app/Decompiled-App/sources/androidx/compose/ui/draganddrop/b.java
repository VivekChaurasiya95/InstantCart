package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.h;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnDragListener, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f6915a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6916c;

    public b() {
        f fVar = new f();
        fVar.q = 0L;
        this.f6915a = fVar;
        this.b = new h(0);
        this.f6916c = new a(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        final f.b bVar = new f.b(dragEvent);
        int action = dragEvent.getAction();
        h hVar = this.b;
        final f fVar = this.f6915a;
        switch (action) {
            case 1:
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                com.facebook.appevents.ml.g.l(fVar, new Function1<f, TraversableNode$Companion$TraverseDescendantsAction>(bVar, fVar, ref$BooleanRef) { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$acceptDragAndDropTransfer$1
                    public final /* synthetic */ Ref$BooleanRef b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.b = ref$BooleanRef;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        f fVar2 = (f) obj;
                        if (!fVar2.n) {
                            return TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
                        }
                        if (fVar2.p != null) {
                            androidx.compose.ui.internal.a.c("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                        }
                        fVar2.p = null;
                        Ref$BooleanRef ref$BooleanRef2 = this.b;
                        ref$BooleanRef2.f87424a = ref$BooleanRef2.f87424a;
                        return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                    }
                });
                boolean z = ref$BooleanRef.f87424a;
                hVar.getClass();
                androidx.collection.f fVar2 = new androidx.collection.f(hVar);
                while (fVar2.hasNext()) {
                    ((f) fVar2.next()).e1(bVar);
                }
                return z;
            case 2:
                fVar.d1(bVar);
                return false;
            case 3:
                return fVar.a1(bVar);
            case 4:
                com.facebook.appevents.ml.g.l(fVar, new DragAndDropNode$onEnded$1(bVar));
                hVar.clear();
                return false;
            case 5:
                fVar.b1(bVar);
                return false;
            case 6:
                fVar.c1(bVar);
                return false;
            default:
                return false;
        }
    }
}
