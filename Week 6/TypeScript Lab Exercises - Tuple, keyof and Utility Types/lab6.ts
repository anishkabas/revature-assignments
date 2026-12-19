export {};

function log(originalMethod: any, context: ClassMethodDecoratorContext) {


    const methodName = String(context.name);

    return function (this: any, ...args: any[]) {
        console.log(`Call ${methodName} w arguments: ${args.join(", ")}`);


        const result = originalMethod.call(this, ...args);
        console.log(`Result: ${result}`);
        return result;


    };
}

class Calculator {

    @log
    add(a: number, b: number): number {

        return a + b;

    }

    @log
    multiply(a: number, b: number): number {

        return a * b;

    }
}

const calculator = new Calculator();

calculator.add(10, 20);

console.log();
calculator.multiply(4, 5);
