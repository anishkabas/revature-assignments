export {};



interface Vehicle {

    id?: number;
    brand?: string;
    model?: string;

}

type RequiredVehicle = Required<Vehicle>;
type ReadonlyVehicle = Readonly<RequiredVehicle>;


const vehicle: ReadonlyVehicle = {

    id: 101,
    brand: "Toyota",
    model: "Innova",

};

console.log(`Vehicle ID: ${vehicle.id}`);

console.log(`Vehicle Brand: ${vehicle.brand}`);

console.log(`Vehicle Model: ${vehicle.model}`);
