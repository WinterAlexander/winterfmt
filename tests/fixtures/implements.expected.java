class Short implements FirstInterface, SecondInterface {}

class Long implements FirstInterface,
		SecondInterface,
		ThirdInterface,
		FourthInterface,
		FifthInterface,
		SixthInterface {}

class ExtendsFits extends Parent
		implements UncleWithSuperLongNameThatWouldNotFitOnTheImplementsLine,
				AuntWithSuperLongNameThatAlsoWouldNotFit {}

class ExtendsTooLong
		extends ParentWithSuperLongNameThatWouldNotFitOnTheFirstLineAlongWithTheClassName
		implements Uncle, Aunt {}

class VeryLongClassNameThatLeavesNoRoomForImplementsOnTheFirstLine<P, R, L> implements One,
		Two,
		Three {}

class Generic implements Comparable<Generic>,
		FirstInterface,
		SecondInterface,
		ThirdInterface,
		FourthInterface {}

class BaseOnlineSessionLike<P, R extends P, L extends OnlineSessionListener<R>>
		implements OnlineSession<P, R, L>, ListenableDelegator<L>, Disposable {}

class ExtendsObject extends Object implements FirstInterface,
		SecondInterface,
		ThirdInterface,
		FourthInterface,
		FifthInterface,
		SixthInterface {}

class SelectListDialog<T> extends BetterScrollPane
		implements ListenableDelegator<SelectListDialogListener<T>> {}

class SelectListDialogMany<T> extends BetterScrollPane
		implements ListenableDelegator<SelectListDialogListener<T>>, AnotherListener<T> {}
