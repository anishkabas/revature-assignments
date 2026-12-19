export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

function addItem(item: NewItem): LibraryItem {
    const newItem: LibraryItem = { id: nextId, ...item };
    nextId++;
    inventory.push(newItem);
    return newItem;
}

function updateItem(id: number, changes: ItemUpdate): void {
    const found = inventory.find((entry) => entry.id === id);
    if (!found) {
        console.log("Item " + id + " not found");
        return;
    }
    Object.assign(found, changes);
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K] {
    return item[key];
}

addItem({ title: "Dune", author: "Frank Herbert", copies: 3, isbn: "978-0441013593" });
addItem({ title: "Emma", author: "Jane Austen", copies: 2 });

console.log("Inventory:");
for (const item of inventory) {
    const summary: ItemSummary = item;
    console.log(item.id + ": " + summary.title + " by " + summary.author);
}

updateItem(2, { copies: 5 });
console.log("");
console.log("Copies of Emma: " + getField(inventory[1], "copies"));

const loans: Loan[] = [
    [1, "Maya", 14],
    [2, "Leo", 7],
];

console.log("");
console.log("Loans:");
for (const loan of loans) {
    const [itemId, borrower, days] = loan;
    console.log("Item " + itemId + " borrowed by " + borrower + " for " + days + " days");
}

const second = inventory[1];
const record: CatalogRecord = { ...second, isbn: second.isbn ?? "N/A" };

console.log("");
console.log("Catalog record:");
console.log(record.id + " | " + record.title + " | " + record.author + " | " + record.copies + " copies | ISBN: " + record.isbn);
