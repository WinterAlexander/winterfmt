class LambdaExpression {
	boolean f() {
		return someVeryLongMethodNameThatTakesALambda(n -> n instanceof Solid
						&& !(n instanceof Movable || n instanceof Liquid));
	}
}
