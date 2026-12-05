package in.swiggy.dls.im.componentkit.items.shoppingList;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84019a;
    public final /* synthetic */ c b;

    public /* synthetic */ g(c cVar, int i2) {
        this.f84019a = i2;
        this.b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f84019a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                int i3 = ShoppingListItemComponent.f84003c;
                cVar.f84014d.invoke();
                break;
            case 1:
                int i4 = ShoppingListItemComponent.f84003c;
                cVar.f84014d.invoke();
                break;
            case 2:
                int i5 = ShoppingListItemSelectButton.f84005c;
                cVar.f84014d.invoke();
                break;
            default:
                int i6 = ShoppingListItemSelectButton.f84005c;
                cVar.f84014d.invoke();
                break;
        }
    }
}
